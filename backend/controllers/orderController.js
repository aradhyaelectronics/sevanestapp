
const Order = require('../models/Order');
const Product = require('../models/Product');
const User = require('../models/User');
const razorpay = require('../utils/razorpay');

// Create a new Razorpay order for external payment
exports.createOrder = async (req, res) => {
  // ... (existing code remains the same)
};

// Create an order and pay directly with the user's wallet
exports.payWithWallet = async (req, res) => {
  const { productId } = req.body;

  try {
    const product = await Product.findById(productId);
    if (!product) {
      return res.status(404).json({ msg: 'Product not found' });
    }

    const user = await User.findById(req.user.id);
    if (!user) {
      return res.status(404).json({ msg: 'User not found' });
    }

    if (user.walletBalance < product.price) {
      return res.status(400).json({ msg: 'Insufficient wallet balance' });
    }

    // Deduct from wallet and create the order
    user.walletBalance -= product.price;
    await user.save();

    const newOrder = new Order({
      userId: req.user.id,
      partnerId: product.partnerId,
      productId,
      amount: product.price,
      status: 'paid', // Mark as paid immediately
      razorpayOrderId: `wallet-payment-${Date.now()}` // Internal ID
    });

    await newOrder.save();

    res.json({ msg: 'Payment successful from wallet', order: newOrder });

  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};


// Get order history for the authenticated user
exports.getMyOrders = async (req, res) => {
    // ... (existing code remains the same)
};
