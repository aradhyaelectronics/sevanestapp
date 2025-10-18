
const express = require('express');
const router = express.Router();
const partnerController = require('../controllers/partnerController');
const { authMiddleware } = require('../middleware/authMiddleware');
const upload = require('../middleware/uploadMiddleware');

// @route   POST api/partner/kyc
// @desc    Upload KYC document for the authenticated Service Partner
// @access  Private (Service Partner only)
router.post('/kyc', [authMiddleware, upload.single('kycDocument')], partnerController.uploadKyc);

// @route   POST api/partner/fcm-token
// @desc    Update FCM token for the authenticated Service Partner
// @access  Private (Service Partner only)
router.post('/fcm-token', authMiddleware, partnerController.updateFcmToken);

// @route   POST api/partner/withdraw
// @desc    Request a withdrawal from the wallet
// @access  Private (Service Partner only)
router.post('/withdraw', authMiddleware, partnerController.requestWithdrawal);

// @route   GET api/partner/stats
// @desc    Get statistics for the authenticated Service Partner
// @access  Private (Service Partner only)
router.get('/stats', authMiddleware, partnerController.getPartnerStats);

module.exports = router;
