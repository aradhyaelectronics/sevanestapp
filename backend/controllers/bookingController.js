
const Booking = require('../models/Booking');
const Service = require('../models/Service');
const User = require('../models/User');
const ServicePartner = require('../models/ServicePartner');
const { messaging } = require('../utils/firebase');
const razorpay = require('../utils/razorpay');

// Create a new booking with wallet-first payment logic
exports.createBooking = async (req, res) => {
  const { serviceId, address, scheduledAt } = req.body;

  try {
    const service = await Service.findById(serviceId);
    if (!service) {
      return res.status(404).json({ msg: 'Service not found' });
    }

    const user = await User.findById(req.user.id);
    if (!user) {
      return res.status(404).json({ msg: 'User not found' });
    }

    // Wallet-first logic
    if (user.walletBalance >= service.basePrice) {
      // Pay with wallet
      user.walletBalance -= service.basePrice;
      await user.save();

      const newBooking = new Booking({
        userId: req.user.id,
        serviceId,
        address,
        scheduledAt,
        status: 'Pending', // Paid and ready for partner
        razorpayOrderId: `wallet-booking-${Date.now()}`
      });

      const booking = await newBooking.save();
      // TODO: Send notification
      return res.json({ paidByWallet: true, booking });

    } else {
      // Proceed to Razorpay
      const options = { amount: service.basePrice * 100, currency: "INR" };
      const razorpayOrder = await razorpay.orders.create(options);

      const newBooking = new Booking({
        userId: req.user.id,
        serviceId,
        address,
        scheduledAt,
        razorpayOrderId: razorpayOrder.id,
        status: 'created'
      });

      await newBooking.save();
      return res.json({ paidByWallet: false, razorpayOrderId: razorpayOrder.id, amount: service.basePrice });
    }

  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};

// ... (rest of the controller)
