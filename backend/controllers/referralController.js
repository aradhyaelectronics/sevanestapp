
const User = require('../models/User');
const { nanoid } = require('nanoid');

// Get the authenticated user's referral code
exports.getReferralCode = async (req, res) => {
  try {
    const user = await User.findById(req.user.id);

    if (!user) {
      return res.status(404).json({ msg: 'User not found' });
    }

    // Generate a referral code if the user doesn't have one
    if (!user.referralCode) {
      user.referralCode = nanoid(8).toUpperCase();
      await user.save();
    }

    res.json({ referralCode: user.referralCode });
  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};
