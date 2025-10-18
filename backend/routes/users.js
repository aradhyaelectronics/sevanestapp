
const express = require('express');
const router = express.Router();
const userController = require('../controllers/userController');
const authMiddleware = require('../middleware/authMiddleware').authMiddleware;

// @route   GET api/users/me
// @desc    Get current user's profile
// @access  Private
router.get('/me', authMiddleware, userController.getMe);

module.exports = router;
