
const User = require('../models/User');
const ServicePartner = require('../models/ServicePartner');
const bcrypt = require('bcryptjs');
const jwt = require('jsonwebtoken');
const { nanoid } = require('nanoid');

exports.register = async (req, res) => {
  const { name, email, phone, password, role, referralCode } = req.body;

  try {
    // Handle referral
    if (referralCode) {
      const referrer = await User.findOne({ referralCode });
      if (referrer) {
        referrer.walletBalance += 100; // Example bonus
        await referrer.save();
      }
    }

    let user;
    if (role === 'Service Partner') {
      user = new ServicePartner({ name, email, phone, password });
    } else {
      user = new User({
        name,
        email,
        phone,
        password,
        referralCode: nanoid(8).toUpperCase()
      });
    }

    const salt = await bcrypt.genSalt(10);
    user.password = await bcrypt.hash(password, salt);
    await user.save();

    res.status(201).json({ message: 'User registered successfully' });
  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};

// ... (login function remains the same)
