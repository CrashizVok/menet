import cors from "cors";
import "dotenv/config";
import express from "express";
import mysql from "mysql2";

const app = express();
const PORT = process?.env?.PORT || 3000;

var conn = mysql.createConnection({
  host: "localhost",
  port: 3306,
  user: "root",
  password: "",
  database: "felvonulasok",
});

app.use(cors());
app.use(express.json());

app.get("/api/demonstrations", async (req, res) => {
  conn.query(
    "SELECT * FROM demonstrations INNER JOIN attendants on demonstrations.leader_id = attendants.id ORDER BY demonstrations.id",
    (err, result) => {
      if (err) {
        return res.status(500).json({ error: err });
      }
      console.log(result);
      res.status(200).json({ result });
    },
  );
});

app.listen(PORT, () => {
  console.log(`Backend listening on http://localhost:${PORT}`);
});

export { app, conn };
