
const User = require('../models/User');
const ServicePartner = require('../models/ServicePartner');

// @desc    Get current user's profile
exports.getMe = async (req, res) => {
  try {
    let user;
    if (req.user.role === 'Service Partner') {
      user = await ServicePartner.findById(req.user.id).select('-password');
    } else {
      user = await User.findById(req.user.id).select('-password');
    }

    if (!user) {
      return res.status(404).json({ msg: 'User not found' });
    }

    res.json(user);
  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};
