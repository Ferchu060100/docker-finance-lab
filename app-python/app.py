from flask import Flask, request, jsonify

app = Flask(__name__)

@app.route("/convert", methods=["GET"])
def convert_currency():
    amount = float(request.args.get("amount", 0))
    rate = 0.92
    return jsonify({
        "usd": amount,
        "eur": round(amount * rate, 2)
    })

if __name__ == "__main__":
    app.run(host="0.0.0.0", port=5000)
