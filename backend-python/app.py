from flask import Flask, request, jsonify
import logging

logging.basicConfig(level=logging.INFO)

app = Flask(__name__)

BOOKS = [
    {"id": 1, "title": "Harry Potter", "author": "J.K. Rowling"},
    {"id": 2, "title": "The Hobbit", "author": "J.R.R. Tolkien"}
]

@app.route('/books')
def get_books():
    query = request.args.get('q', '').lower()
    results = [book for book in BOOKS if query in book['title'].lower()]
    app.logger.info("Books searched with query '%s': %s", query, results)
    return jsonify(results)

if __name__ == '__main__':
    app.run(host='0.0.0.0')
