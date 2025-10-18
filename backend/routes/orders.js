
const express = require('express');
const router = express.Router();
const orderController = require('../controllers/orderController');
const authMiddleware = require('../middleware/authMiddleware').authMiddleware;

// @route   POST api/orders
// @desc    Create a new Razorpay order
// @access  Private
router.post('/', authMiddleware, orderController.createOrder);

// @route   POST api/orders/pay-with-wallet
// @desc    Create an order and pay directly with the user's wallet
// @access  Private
router.post('/pay-with-wallet', authMiddleware, orderController.payWithWallet);

// @route   GET api/orders/myorders
// @desc    Get order history for a user
// @access  Private
router.get('/myorders', authMiddleware, orderController.getMyOrders);

module.exports = router;
