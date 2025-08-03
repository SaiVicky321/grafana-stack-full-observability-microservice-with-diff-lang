const express = require('express');
const axios = require('axios');
const app = express();
const PORT = 3000;

app.get('/books', async (req, res) => {
  const { q } = req.query;
  console.log(`Searching for books with query: "${q}"`);
  try {
    const response = await axios.get(`http://bff-java:8080/api/books?q=${q}`);
    res.json(response.data);
  } catch (e) {
    console.error(e);
    res.status(500).json({ error: e.toString() });
  }
});

app.listen(PORT, () => {
  console.log(`Frontend running on ${PORT}`);
});
