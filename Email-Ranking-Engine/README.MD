# Email Ranking Engine (Prototype)

## 🚀 Overview

This project demonstrates how real systems rank items (emails, search results, feeds) using:

- Feature Engineering  
- Linear Models  
- Feature Scaling  
- Feedback-based Learning  

Instead of sorting emails by time, we compute an **importance score** and rank accordingly.

---

## 🧠 Core Idea

We compute a score:

score = w1*x1 + w2*x2 + w3*x3

Where:
- x1 = recency  
- x2 = sender importance  
- x3 = interaction score  

This is a **linear model**.

---

## 🔄 Full Flow

1. Raw signals (time, clicks, sender)
2. → Features (recency, sender score, interaction)
3. → Scaling (0–1)
4. → Score (linear model)
5. → Ranking (sort)
6. → User action (B > A)
7. → Compare (model vs user)
8. → Update weights
9. → Better ranking next time

---

## 🔍 Step-by-Step Explanation

### 1. Raw Signals

Real-world data:
- email timestamp  
- sender interaction  
- user clicks  

Not directly usable.

---

### 2. Feature Engineering

Convert signals → meaningful values:

recency = 1 / (1 + age_in_hours)
sender_score = interactions / max_interactions
interaction_score = clicks / max_clicks


👉 Converts real-world signals into model inputs.

---

### 3. Feature Scaling

x_scaled = (x - min) / (max - min)


### ❌ Without scaling
- large values dominate  
- model ignores other features  

### ✅ With scaling
- all features contribute fairly  
- stable learning  

👉 In this prototype, values are already normalized.

---

### 4. Scoring (Linear Model)

score = w1x1 + w2x2 + w3*x3

example : 0.50.8 + 0.30.6 + 0.2*0.4 = 0.66


---

### 5. Ranking

Sort emails by score (descending)

👉 highest score = highest priority

---

### 6. User Feedback

User clicks B: ( B > A )

👉 This is ground truth (not a feature)

---

### 7. Comparison

Model predicted: A > B
User preference : B > A


👉 mismatch → error

---

### 8. Learning (Weight Update)


Δfeature = feature(B) - feature(A)

w = w + (η × Δfeature)


Where:
- η = learning rate (~0.1)

👉 Adjusts weights based on user behavior

---

### 9. Improvement

- weights adapt  
- ranking improves over time  
- personalization emerges  

---

## 🧠 Concepts Used

### Linear Model

score = Σ (wi × xi)

---

### Feature Scaling

x_scaled = (x - min) / (max - min)

---

### Gradient Descent (intuition)

w = w + (η × error × feature)

---

## 🔥 Key Insight

- Gradient tells direction  
- Learning rate controls step size  
- Stability = smooth decrease in loss  

---

## 📌 Why This Matters

This is the foundation of:

- Search ranking  
- Recommendation systems  
- Social feeds  
- Ads ranking  

---

## 📂 Code

Single-file prototype: EmailRanker.java


Covers:
- feature computation (recency decay)  
- linear scoring  
- ranking  
- learning from feedback  

---

## 🛠 Run

javac EmailRanker.java
java EmailRanker


---

## ⚠️ Note

This is a **conceptual prototype**.

Real systems:
- use 100+ features  
- learn weights from large datasets  

---

## ❓ Next Step

How do we derive:

w = w + (η × gradient)

from minimizing loss?

(Hint: derivatives + gradient descent)
 


