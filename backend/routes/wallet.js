
const express = require('express');
const router = express.Router();
const walletController = require('../controllers/walletController');
const authMiddleware = require('../middleware/authMiddleware');

// @route   GET api/wallet/balance
// @desc    Get user wallet balance
// @access  Private
router.get('/balance', authMiddleware, walletController.getWalletBalance);

// @route   POST api/wallet/recharge
// @desc    Create a Razorpay order for wallet recharge
// @access  Private
router.post('/recharge', authMiddleware, walletController.createRechargeOrder);

// @route   POST api/wallet/verify
// @desc    Verify Razorpay payment and update wallet
// @access  Public (webhook from Razorpay)
router.post('/verify', walletController.verifyPayment);

module.exports = router;
