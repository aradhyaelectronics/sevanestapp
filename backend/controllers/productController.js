
const Product = require('../models/Product');

// Get all approved products, with optional city and text search
exports.getProducts = async (req, res) => {
  try {
    const { city, search } = req.query;
    let query = { isApproved: true };

    if (city) {
      query.city = city;
    }

    if (search) {
      query.$text = { $search: search };
    }

    const products = await Product.find(query);
    res.json(products);
  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};

// ... (createProduct remains the same)
