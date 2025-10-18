
const express = require('express');
const router = express.Router();
const adminController = require('../controllers/adminController');
const { authMiddleware, adminMiddleware } = require('../middleware/authMiddleware');

// Dashboard Stats
router.get('/stats', [authMiddleware, adminMiddleware], adminController.getDashboardStats);

// Product Routes
router.get('/products', [authMiddleware, adminMiddleware], adminController.getAllProducts);
router.put('/products/:id/approve', [authMiddleware, adminMiddleware], adminController.approveProduct);

// User & Partner Management Routes
router.get('/users', [authMiddleware, adminMiddleware], adminController.getUsers);
router.put('/users/:id/approve-kyc', [authMiddleware, adminMiddleware], adminController.approveKyc);

// Subscription Plan Management Routes
router.get('/subscriptions', [authMiddleware, adminMiddleware], adminController.getSubscriptionPlans);
router.post('/subscriptions', [authMiddleware, adminMiddleware], adminController.createSubscriptionPlan);
router.put('/subscriptions/:id', [authMiddleware, adminMiddleware], adminController.updateSubscriptionPlan);
router.delete('/subscriptions/:id', [authMiddleware, adminMiddleware], adminController.deleteSubscriptionPlan);

// Static Content Management
router.post('/static/:pageCode', [authMiddleware, adminMiddleware], adminController.updateStaticContent);

// Withdrawal Management Routes
router.get('/withdrawals', [authMiddleware, adminMiddleware], adminController.getWithdrawalRequests);
router.put('/withdrawals/:id/approve', [authMiddleware, adminMiddleware], adminController.approveWithdrawal);


module.exports = router;
