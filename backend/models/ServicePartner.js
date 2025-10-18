
const mongoose = require('mongoose');

const ServicePartnerSchema = new mongoose.Schema({
  name: {
    type: String,
    required: true
  },
  email: {
    type: String,
    required: true,
    unique: true
  },
  phone: {
    type: String,
    required: true
  },
  password: {
    type: String,
    required: true
  },
  role: {
    type: String,
    default: 'Service Partner'
  },
  fcmToken: {
    type: String
  },
  kycStatus: {
    type: String,
    enum: ['Pending', 'Approved', 'Rejected'],
    default: 'Pending'
  },
  kycDocumentType: {
    type: String
  },
  kycDocumentUrl: {
    type: String
  },
  serviceCategories: [{
    type: String
  }],
  subscription: {
    plan: String,
    expiresAt: Date
  },
  walletBalance: {
    type: Number,
    default: 0
  }
});

module.exports = mongoose.model('ServicePartner', ServicePartnerSchema);
