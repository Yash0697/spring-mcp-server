db = db.getSiblingDB('ecommerce'); // Create/use 'ecommerce' DB

db.products.insertMany([
    {
        name: "iPhone 15 Pro",
        category: "Electronics",
        price: 1299.99,
        stock: 50,
        description: "Latest Apple iPhone with A17 Pro chip and titanium build",
        createdAt: new Date()
    },
    {
        name: "Samsung Galaxy S24 Ultra",
        category: "Electronics",
        price: 1199.99,
        stock: 75,
        description: "Flagship Samsung phone with S Pen and advanced camera system",
        createdAt: new Date()
    },
    {
        name: "Nike Air Zoom Pegasus 40",
        category: "Footwear",
        price: 149.99,
        stock: 120,
        description: "Popular running shoes designed for comfort and performance",
        createdAt: new Date()
    },
    {
        name: "Levi’s 511 Slim Jeans",
        category: "Clothing",
        price: 89.99,
        stock: 200,
        description: "Slim fit jeans made from high-quality stretch denim",
        createdAt: new Date()
    },
    {
        name: "Sony WH-1000XM5",
        category: "Electronics",
        price: 399.99,
        stock: 100,
        description: "Noise-canceling wireless headphones with premium sound",
        createdAt: new Date()
    }
]);
