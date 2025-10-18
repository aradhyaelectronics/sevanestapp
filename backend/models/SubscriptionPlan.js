
const mongoose = require('mongoose');

const SubscriptionPlanSchema = new mongoose.Schema({
  name: {
    type: String,
    required: true
  },
  price: {
    type: Number,
    required: true
  },
  durationInDays: {
    type: Number,
    required: true
  }
});

module.exports = mongoose.model('SubscriptionPlan', SubscriptionPlanSchema);
