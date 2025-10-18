
const ServicePartner = require('../models/ServicePartner');
const WithdrawalRequest = require('../models/WithdrawalRequest');
const Order = require('../models/Order');

// ... (uploadKyc, updateFcmToken, and requestWithdrawal remain the same)

// Get statistics for the authenticated Service Partner
exports.getPartnerStats = async (req, res) => {
  try {
    if (req.user.role !== 'Service Partner') {
      return res.status(401).json({ msg: 'User not authorized' });
    }

    const partner = await ServicePartner.findById(req.user.id);
    if (!partner) {
      return res.status(404).json({ msg: 'Service Partner not found' });
    }

    // Calculate total revenue from product sales
    const revenueResult = await Order.aggregate([
      { $match: { partnerId: partner._id, status: 'paid' } },
      { $group: { _id: null, totalRevenue: { $sum: '$amount' } } }
    ]);
    
    const totalRevenue = revenueResult.length > 0 ? revenueResult[0].totalRevenue : 0;

    res.json({
      walletBalance: partner.walletBalance,
      totalRevenue,
      kycStatus: partner.kycStatus,
      subscription: partner.subscription
    });

  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};
