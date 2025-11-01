"use client";
import { useEffect, useState } from "react";

type Product = {
    id: number;
    name: string;
    price: number;
};

export default function ProjectsPage() {
    const [products, setProducts] = useState<Product[]>([]);
    const [name, setName] = useState("");
    const [price, setPrice] = useState(0);

    // Fetch products on page load
    useEffect(() => {
        fetch("http://localhost:8080/products")
            .then((res) => res.json())
            .then((data) => setProducts(data));
    }, []);

    // Submit product to backend
    const handleAdd = async () => {
        await fetch("http://localhost:8080/products", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ id: Math.floor(Math.random()*10000), name, price }),
        });
        // Refresh list
        const updated = await fetch("http://localhost:8080/products").then((res) =>
            res.json()
        );
        setProducts(updated);
        setName("");
        setPrice(0);
    };

    return (
        <div style={{ padding: "2rem" }}>
            <h1>My Projects</h1>

            <ul>
                {products.map((p) => (
                    <li key={p.id}>
                        <strong>{p.name}</strong> — ${p.price}
                    </li>
                ))}
            </ul>

            <h3>Add New Product</h3>
            <input
                placeholder="name"
                value={name}
                onChange={(e) => setName(e.target.value)}
            />
            <input
                type="number"
                placeholder="price"
                value={price}
                onChange={(e) => setPrice(Number(e.target.value))}
            />
            <button onClick={handleAdd}>Add</button>
        </div>
    );
}
