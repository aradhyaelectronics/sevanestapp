
const express = require('express');
const router = express.Router();
const referralController = require('../controllers/referralController');
const authMiddleware = require('../middleware/authMiddleware');

// @route   GET api/referral/code
// @desc    Get the authenticated user's referral code
// @access  Private
router.get('/code', authMiddleware, referralController.getReferralCode);

module.exports = router;
