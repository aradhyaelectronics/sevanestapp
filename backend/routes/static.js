
const express = require('express');
const router = express.Router();
const staticController = require('../controllers/staticController');
const { adminMiddleware } = require('../middleware/authMiddleware'); // Assuming an admin middleware

// @route   GET api/static/:pageCode
// @desc    Get static content for a page
// @access  Public
router.get('/:pageCode', staticController.getStaticContent);

// @route   POST api/static/:pageCode
// @desc    Update static content for a page
// @access  Private (Admin only)
router.post('/:pageCode', adminMiddleware, staticController.updateStaticContent);

module.exports = router;
