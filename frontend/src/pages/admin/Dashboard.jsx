/* This file lets an inventory admin view stock, update stock, and track availability. */
import React, { useEffect, useState } from 'react';
import { api } from '../../services/api';

// This method returns the availability label for one product.
function getAvailabilityLabel(product) {
  if (product.stock <= 0) {
    return 'Out of Stock';
  }

  if (product.stock <= 5) {
    return 'Low Stock';
  }

  return 'Available';
}

// This method counts products by one availability label.
function countProductsByAvailability(products, label) {
  let productCount = 0;

  for (let index = 0; index < products.length; index += 1) {
    if (getAvailabilityLabel(products[index]) === label) {
      productCount = productCount + 1;
    }
  }

  return productCount;
}

// This method filters the product list using search text and availability.
function buildFilteredProducts(products, searchText, selectedAvailability) {
  const filteredProducts = [];
  const normalizedSearch = searchText.trim().toLowerCase();

  for (let index = 0; index < products.length; index += 1) {
    const currentProduct = products[index];
    const availabilityLabel = getAvailabilityLabel(currentProduct);
    const matchesAvailability = selectedAvailability === 'All' || availabilityLabel === selectedAvailability;

    let matchesSearch = true;

    if (normalizedSearch) {
      matchesSearch = false;

      if (currentProduct.name && currentProduct.name.toLowerCase().includes(normalizedSearch)) {
        matchesSearch = true;
      }

      if (!matchesSearch && currentProduct.category && currentProduct.category.toLowerCase().includes(normalizedSearch)) {
        matchesSearch = true;
      }

      if (!matchesSearch && currentProduct.sellerName && currentProduct.sellerName.toLowerCase().includes(normalizedSearch)) {
        matchesSearch = true;
      }
    }

    if (matchesAvailability && matchesSearch) {
      filteredProducts.push(currentProduct);
    }
  }

  return filteredProducts;
}

// This method renders the inventory dashboard page.
export default function AdminDashboard() {
  const [products, setProducts] = useState([]);
  const [stockValues, setStockValues] = useState({});
  const [searchText, setSearchText] = useState('');
  const [selectedAvailability, setSelectedAvailability] = useState('All');
  const [statusMessage, setStatusMessage] = useState('');

  // This method loads the stock data when the page opens.
  useEffect(() => {
    loadInventory();
  }, []);

  // This method asks the backend for the current product stock list.
  const loadInventory = async () => {
    try {
      const response = await api.getProducts();
      const loadedProducts = response.data;
      const nextStockValues = {};

      for (let index = 0; index < loadedProducts.length; index += 1) {
        const currentProduct = loadedProducts[index];
        nextStockValues[currentProduct.id] = String(currentProduct.stock);
      }

      setProducts(loadedProducts);
      setStockValues(nextStockValues);
    } catch (error) {
      console.error('Failed to load inventory', error);
      setStatusMessage('Could not load inventory right now.');
    }
  };

  // This method changes the stock input value for one product row.
  const handleStockValueChange = (productId, value) => {
    const nextStockValues = { ...stockValues };
    nextStockValues[productId] = value;
    setStockValues(nextStockValues);
  };

  // This method sends a stock update for one product.
  const handleUpdateStock = async (productId) => {
    const nextValue = Number(stockValues[productId]);

    try {
      await api.updateStock(productId, nextValue);
      setStatusMessage('Inventory updated successfully.');
      loadInventory();
    } catch (error) {
      console.error('Failed to update stock', error);
      setStatusMessage('Could not update inventory.');
    }
  };

  const availableCount = countProductsByAvailability(products, 'Available');
  const lowStockCount = countProductsByAvailability(products, 'Low Stock');
  const outOfStockCount = countProductsByAvailability(products, 'Out of Stock');
  const filteredProducts = buildFilteredProducts(products, searchText, selectedAvailability);

  return (
    <div style={{ display: 'grid', gap: '24px' }}>
      <div className="card">
        <h1>Inventory Dashboard</h1>
        <p style={{ marginTop: '10px', color: 'var(--amz-text-light)' }}>
          Use this page to view stock levels, update inventory, and track product availability.
        </p>

        <div style={{ display: 'grid', gap: '16px', gridTemplateColumns: 'repeat(auto-fit, minmax(180px, 1fr))', marginTop: '20px' }}>
          <div style={{ padding: '18px', borderRadius: '20px', background: 'var(--surface-soft)' }}>
            <p className="input-label">Total Items</p>
            <h3>{products.length}</h3>
          </div>
          <div style={{ padding: '18px', borderRadius: '20px', background: 'var(--surface-soft)' }}>
            <p className="input-label">Available</p>
            <h3>{availableCount}</h3>
          </div>
          <div style={{ padding: '18px', borderRadius: '20px', background: 'var(--surface-soft)' }}>
            <p className="input-label">Low Stock</p>
            <h3>{lowStockCount}</h3>
          </div>
          <div style={{ padding: '18px', borderRadius: '20px', background: 'var(--surface-soft)' }}>
            <p className="input-label">Out of Stock</p>
            <h3>{outOfStockCount}</h3>
          </div>
        </div>
      </div>

      <div className="card">
        <h2>Track Availability</h2>
        <div style={{ display: 'grid', gap: '16px', gridTemplateColumns: 'minmax(0, 1fr) 220px', marginTop: '18px' }}>
          <div className="input-group" style={{ margin: 0 }}>
            <label className="input-label">Search Products</label>
            <input
              type="text"
              className="input-field"
              placeholder="Search by product, category, or seller"
              value={searchText}
              onChange={(event) => setSearchText(event.target.value)}
            />
          </div>

          <div className="input-group" style={{ margin: 0 }}>
            <label className="input-label">Availability</label>
            <select
              className="input-field"
              value={selectedAvailability}
              onChange={(event) => setSelectedAvailability(event.target.value)}
            >
              <option value="All">All</option>
              <option value="Available">Available</option>
              <option value="Low Stock">Low Stock</option>
              <option value="Out of Stock">Out of Stock</option>
            </select>
          </div>
        </div>

        {statusMessage && (
          <p style={{ marginTop: '16px', color: 'var(--amz-text-light)' }}>{statusMessage}</p>
        )}
      </div>

      <div className="card">
        <h2>View Stock Levels</h2>
        <p style={{ marginTop: '8px', color: 'var(--amz-text-light)' }}>
          Update inventory directly in each row and review the current availability status.
        </p>

        <div style={{ display: 'grid', gap: '16px', marginTop: '20px' }}>
          {filteredProducts.length === 0 ? (
            <p style={{ color: 'var(--amz-text-light)' }}>No products matched the current filters.</p>
          ) : (
            filteredProducts.map((product) => (
              <div
                key={product.id}
                style={{
                  display: 'grid',
                  gap: '14px',
                  gridTemplateColumns: 'minmax(0, 1fr) 120px 140px auto',
                  padding: '18px',
                  borderRadius: '20px',
                  background: 'var(--surface-soft)',
                  border: '1px solid rgba(201, 173, 153, 0.2)',
                  alignItems: 'center',
                }}
              >
                <div>
                  <div style={{ display: 'flex', gap: '10px', alignItems: 'center', flexWrap: 'wrap' }}>
                    <h3>{product.name}</h3>
                    <span className="badge badge-success">{product.category}</span>
                  </div>
                  <p style={{ marginTop: '8px', color: 'var(--amz-text-light)' }}>
                    Seller: {product.sellerName || product.sellerEmail || 'Unknown seller'}
                  </p>
                </div>

                <div>
                  <p className="input-label">Stock</p>
                  <p>{product.stock}</p>
                </div>

                <div>
                  <p className="input-label">Availability</p>
                  {getAvailabilityLabel(product) === 'Available' && (
                    <span className="badge badge-success">Available</span>
                  )}
                  {getAvailabilityLabel(product) === 'Low Stock' && (
                    <span className="badge badge-danger" style={{ backgroundColor: '#fff0db', color: '#c56c00' }}>Low Stock</span>
                  )}
                  {getAvailabilityLabel(product) === 'Out of Stock' && (
                    <span className="badge badge-danger">Out of Stock</span>
                  )}
                </div>

                <div style={{ display: 'flex', gap: '10px', alignItems: 'flex-end', flexWrap: 'wrap', justifyContent: 'flex-end' }}>
                  <div className="input-group" style={{ width: '110px', margin: 0 }}>
                    <label className="input-label">New Stock</label>
                    <input
                      type="number"
                      min="0"
                      className="input-field"
                      value={stockValues[product.id] || '0'}
                      onChange={(event) => handleStockValueChange(product.id, event.target.value)}
                    />
                  </div>
                  <button type="button" className="btn btn-primary" onClick={() => handleUpdateStock(product.id)}>
                    Update
                  </button>
                </div>
              </div>
            ))
          )}
        </div>
      </div>
    </div>
  );
}
