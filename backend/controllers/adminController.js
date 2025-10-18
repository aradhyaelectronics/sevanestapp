
const Product = require('../models/Product');
const User = require('../models/User');
const ServicePartner = require('../models/ServicePartner');
const SubscriptionPlan = require('../models/SubscriptionPlan');
const StaticContent = require('../models/StaticContent');
const WithdrawalRequest = require('../models/WithdrawalRequest');
const Order = require('../models/Order');

// ... (all existing admin controller functions)

// Get Dashboard Stats
exports.getDashboardStats = async (req, res) => {
  try {
    const totalUsers = await User.countDocuments();
    const totalPartners = await ServicePartner.countDocuments();
    const pendingKyc = await ServicePartner.countDocuments({ kycStatus: 'Pending' });

    const revenueResult = await Order.aggregate([
      { $match: { status: 'paid' } },
      { $group: { _id: null, totalRevenue: { $sum: '$amount' } } }
    ]);
    
    const totalRevenue = revenueResult.length > 0 ? revenueResult[0].totalRevenue : 0;

    res.json({
      totalUsers,
      totalPartners,
      pendingKyc,
      totalRevenue
    });

  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};
