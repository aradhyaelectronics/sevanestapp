
const SubscriptionPlan = require('../models/SubscriptionPlan');
const ServicePartner = require('../models/ServicePartner');

// Get all subscription plans
exports.getSubscriptionPlans = async (req, res) => {
  try {
    const plans = await SubscriptionPlan.find();
    res.json(plans);
  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};

// Create a new subscription for a Service Partner
exports.createSubscription = async (req, res) => {
  const { planId } = req.body;

  try {
    // Check if the user is a Service Partner
    if (req.user.role !== 'Service Partner') {
      return res.status(401).json({ msg: 'User not authorized' });
    }

    const plan = await SubscriptionPlan.findById(planId);
    if (!plan) {
      return res.status(404).json({ msg: 'Plan not found' });
    }

    const partner = await ServicePartner.findById(req.user.id);
    if (!partner) {
      return res.status(404).json({ msg: 'Service Partner not found' });
    }

    const expiresAt = new Date();
    expiresAt.setDate(expiresAt.getDate() + plan.durationInDays);

    partner.subscription = {
      plan: plan.name,
      expiresAt
    };

    await partner.save();

    res.json({ msg: 'Subscription successful', partner });
  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};
