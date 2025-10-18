
const StaticContent = require('../models/StaticContent');

// Get static content for a page
exports.getStaticContent = async (req, res) => {
  try {
    const content = await StaticContent.findOne({ pageCode: req.params.pageCode });
    if (!content) {
      return res.status(404).json({ msg: 'Content not found' });
    }
    res.json(content);
  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};

// Update static content for a page
exports.updateStaticContent = async (req, res) => {
  const { title, content } = req.body;

  try {
    const updatedContent = await StaticContent.findOneAndUpdate(
      { pageCode: req.params.pageCode },
      { title, content },
      { new: true, upsert: true }
    );
    res.json(updatedContent);
  } catch (err) {
    console.error(err.message);
    res.status(500).send('Server error');
  }
};
