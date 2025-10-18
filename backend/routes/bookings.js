
const express = require('express');
const router = express.Router();
const bookingController = require('../controllers/bookingController');
const { authMiddleware, adminMiddleware } = require('../middleware/authMiddleware');

// @route   POST api/bookings
// @desc    Create a new booking by a user
// @access  Private
router.post('/', authMiddleware, bookingController.createBooking);

// @route   GET api/bookings/mybookings
// @desc    Get booking history for a user
// @access  Private
router.get('/mybookings', authMiddleware, bookingController.getMyBookings);

// @route   GET api/bookings/available
// @desc    Get all available (pending) jobs for Service Partners
// @access  Private (Service Partner only)
router.get('/available', authMiddleware, bookingController.getAvailableJobs);

// @route   PUT api/bookings/:id/accept
// @desc    Service Partner accepts a job
// @access  Private (Service Partner only)
router.put('/:id/accept', authMiddleware, bookingController.acceptJob);

// @route   GET api/bookings/partner/myjobs
// @desc    Get all jobs accepted by the authenticated Service Partner
// @access  Private (Service Partner only)
router.get('/partner/myjobs', authMiddleware, bookingController.getPartnerJobs);


module.exports = router;
