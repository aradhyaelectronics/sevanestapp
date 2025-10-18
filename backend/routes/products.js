
const express = require('express');
const router = express.Router();
const productController = require('../controllers/productController');
const authMiddleware = require('../middleware/authMiddleware');

// @route   GET api/products
// @desc    Get all approved products
// @access  Public
router.get('/', productController.getProducts);

// @route   POST api/products
// @desc    Create a product (for Service Partners)
// @access  Private (Service Partner only)
router.post('/', authMiddleware, productController.createProduct);

module.exports = router;
