
const mongoose = require('mongoose');

const StaticContentSchema = new mongoose.Schema({
  pageCode: {
    type: String,
    required: true,
    unique: true // e.g., 'about', 'terms', 'policy'
  },
  title: {
    type: String,
    required: true
  },
  content: {
    type: String,
    required: true
  }
});

module.exports = mongoose.model('StaticContent', StaticContentSchema);
