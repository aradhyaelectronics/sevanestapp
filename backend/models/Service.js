
const mongoose = require('mongoose');

const ServiceSchema = new mongoose.Schema({
  name: {
    type: String,
    required: true
  },
  category: {
    type: String,
    required: true // e.g., 'Home', 'Office', 'RO'
  },
  description: {
    type: String
  },
  basePrice: {
    type: Number,
    required: true
  }
});

// Create a text index for searching
ServiceSchema.index({ name: 'text', description: 'text' });

module.exports = mongoose.model('Service', ServiceSchema);
