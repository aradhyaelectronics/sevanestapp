
const User = require('../models/User');
const Booking = require('../models/Booking');
const crypto = require('crypto');

// ... (getWalletBalance and createRechargeOrder remain the same)

// Verify Razorpay payment and update wallet OR booking status
exports.verifyPayment = async (req, res) => {
  const secret = process.env.RAZORPAY_WEBHOOK_SECRET;

  const shasum = crypto.createHmac('sha256', secret);
  shasum.update(JSON.stringify(req.body));
  const digest = shasum.digest('hex');

  if (digest === req.headers['x-razorpay-signature']) {
    const { event, payload } = req.body;
    
    if (event === 'payment.captured') {
        const { order_id, amount, email } = payload.payment.entity;

        try {
            // Check if it is a booking payment
            const booking = await Booking.findOne({ razorpayOrderId: order_id });
            if (booking) {
                booking.status = 'Pending'; // Ready for partner to accept
                booking.razorpayPaymentId = payload.payment.entity.id;
                await booking.save();
                console.log('Booking status updated for order:', order_id);
            } else {
                // Assume it is a wallet recharge
                const user = await User.findOne({ email });
                if (user) {
                    user.walletBalance += amount / 100;
                    await user.save();
                    console.log('Wallet recharged for:', email);
                }
            }
        } catch (err) {
            console.error('Error during payment verification:', err.message);
            return res.status(500).send('Server error');
        }
    }
    
    res.json({ status: 'ok' });

  } else {
    res.status(400).send('Invalid signature');
  }
};
