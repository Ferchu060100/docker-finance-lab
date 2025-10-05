const express = require("express");
const app = express();

app.get("/interest", (req, res) => {
  const principal = parseFloat(req.query.principal || 1000);
  const rate = parseFloat(req.query.rate || 5) / 100;
  const years = parseInt(req.query.years || 1);
  const result = principal * Math.pow(1 + rate, years);
  res.json({ principal, rate, years, total: result.toFixed(2) });
});

app.listen(3000, "0.0.0.0", () => console.log("Node API running on port 3000"));
