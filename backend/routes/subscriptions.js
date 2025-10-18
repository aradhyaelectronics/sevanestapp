
const express = require('express');
const router = express.Router();
const subscriptionController = require('../controllers/subscriptionController');
const authMiddleware = require('../middleware/authMiddleware');

// @route   GET api/subscriptions/plans
// @desc    Get all subscription plans
// @access  Public
router.get('/plans', subscriptionController.getSubscriptionPlans);

// @route   POST api/subscriptions/create
// @desc    Create a subscription for a Service Partner
// @access  Private (Service Partner only)
router.post('/create', authMiddleware, subscriptionController.createSubscription);

module.exports = router;
