# 🍽️ MongoDB Restaurant Queries — Practice Exercise

> **Scenario:** You've been handed a dataset of NYC restaurants. Your job: slice, dice, and query your way through it like a seasoned data chef. 🧑‍🍳

---

## ⚙️ Setup

1. Download the dataset → [restaurants.json](https://drive.google.com/file/d/1JvQsGXFIu5tZ3uIfMSrQWk8UihOhY6pS/view?usp=sharing)
2. Import it into your local MongoDB server:
   ```bash
   mongoimport --db nyc --collection restaurants --file restaurants.json --jsonArray
   ```
3. Open your MongoDB shell and switch to the database:
   ```js
   use nyc
   ```

---

## 🗂️ Document Structure

Here's what a single restaurant document looks like — get familiar with it!

```json
{
  "address": {
    "building": "1007",
    "coord": [ -73.856077, 40.848447 ],
    "street": "Morris Park Ave",
    "zipcode": "10462"
  },
  "borough": "Bronx",
  "cuisine": "Bakery",
  "grades": [
    { "date": { "$date": 1393804800000 }, "grade": "A", "score": 2 },
    { "date": { "$date": 1378857600000 }, "grade": "A", "score": 6 },
    { "date": { "$date": 1358985600000 }, "grade": "A", "score": 10 },
    { "date": { "$date": 1322006400000 }, "grade": "A", "score": 9 },
    { "date": { "$date": 1299715200000 }, "grade": "B", "score": 14 }
  ],
  "name": "Morris Park Bake Shop",
  "restaurant_id": "30075445"
}
```

---

## 📋 Queries

### 🔍 Basic Retrieval

**Q1.** Display **all documents** in the `restaurants` collection.
```js
db.restaurants.find();
```

**Q2.** Display only `restaurant_id`, `name`, `borough`, and `cuisine` for all restaurants.
```js
db.restaurants.find({}, {
  restaurant_id: 1,
  name: 1,
  borough: 1,
  cuisine: 1
});
```

**Q3.** Same as above, but **exclude `_id`** from the results.
```js
db.restaurants.find({}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  borough: 1,
  cuisine: 1
});
```

**Q4.** Display `restaurant_id`, `name`, `borough`, and `zipcode` — again without `_id`.
```js
db.restaurants.find({}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  borough: 1,
  "address.zipcode": 1
});
```

---

### 📍 Filtering by Location & Borough

**Q5.** Find all restaurants located in the **Bronx**.
```js
db.restaurants.find({
  borough: "Bronx"
})
```

**Q6.** Show only the **first 5** restaurants in the Bronx.
```js
db.restaurants.find({
  borough: "Bronx"
}).limit(5)
```

**Q7.** Skip the first 5 Bronx restaurants and show the **next 5**.
```js
db.restaurants.find({
  borough: "Bronx"
}).skip(5).limit(5)
```

**Q10.** Find restaurants with a latitude value **less than -95.754168**.
```js
db.restaurants.find({
  "address.coord": { $lt: -95.754168 }
})
```

---

### 🏆 Score-Based Filtering

**Q8.** Find restaurants that achieved a score **greater than 90**.

> 💡 **Two approaches:**
>
> *At least one grade over 90:*
> ```js
> db.restaurants.find({
>   grades: {
>     $elemMatch: {
>       "score": { $gt: 90 }
>     }
>   }
> });
> ```
> *All grades over 90:*
> ```js
> db.restaurants.find({
>   grades: {
>     $all: [{
>       score: { $gt: 90 }
>     }]
>   }
> });
> ```

**Q9.** Find restaurants with a score **between 80 and 100** (exclusive).
> 💡 **Two approaches:**
>
> *At least one grade between 80 and 100:*
> ```js
> db.restaurants.find({
>   grades: {
>     $elemMatch: {
>       "score": { $gt: 80, $lt: 100 }
>     }
>   }
> });
> ```
> *All grades between 80 and 100:*
> ```js
> db.restaurants.find({
>   grades: {
>     $all: [{
>       score: { $gt: 80, $lt: 100 }
>     }]
>   }
> });
> ```

**Q20.** Find `restaurant_id`, `name`, `borough`, and `cuisine` for restaurants with a score **not more than 10**.
> 💡 **Two approaches:**
>
> *At least one grade not more than 10:*
> ```js
> db.restaurants.find({
>   "grades.score": { $lte: 10 }
> }, {
>   _id: 0,
>   restaurant_id: 1,
>   name: 1,
>   borough: 1,
>   cuisine: 1
> });
> ```
> *All grades not more than 10:* ***NOT WORKING***
> ```js
> db.restaurants.find({
>   grades: {
>     $all: [{
>       score: { $lte: 10 }
>     }]
>   }
> }, {
>   _id: 0,
>   restaurant_id: 1,
>   name: 1,
>   borough: 1,
>   cuisine: 1
> });
> ```

**Q30.** Find `restaurant_id`, `name`, and `grades` for restaurants where the score is **divisible by 7** (remainder = 0).
> 💡 **Two approaches:**
>
> *At least one grade value divisible by 7:*
> ```js
> db.restaurants.find({
>   "grades.score": { $mod: [7, 0] }
> }, {
>   _id: 0,
>   restaurant_id: 1,
>   name: 1,
>   borough: 1,
>   cuisine: 1
> });
> ```
> *All grades value divisible by 7:* ***NOT WORKING***
> ```js
> db.restaurants.find({
>   grades: {
>     $all: [{
>       score: { $mod: [7, 0] }
>     }]
>   }
> }, {
>   _id: 0,
>   restaurant_id: 1,
>   name: 1,
>   borough: 1,
>   cuisine: 1
> });
> ```

---

### 🌍 Geo + Cuisine Filtering

**Q11.** Find restaurants that:
- Do **not** serve American cuisine
- Have a score **greater than 70**
- Are located at a latitude **less than -65.754168**
```js
db.restaurants.find({
  $and: [
    { cuisine: { $ne: "American " } },
    { "grades.score": { $gt: 70 } },
    { "address.coord.1": { $lt: -65.754168  }}
  ]
});
```


**Q12.** Same as Q11, but **without using the `$and` operator**.
```js
db.restaurants.find({
  cuisine: { $ne: "American " },
  "grades.score": { $gt: 70 },
  "address.coord.1": { $lt: -65.754168 }
});
```

**Q17.** Find restaurants in the **Bronx** that serve either **American** or **Chinese** cuisine.
```js
db.restaurants.find({
  borough: "Bronx",
  cuisine: { $in: ["American ", "Chinese"] }
})
```
---

### 🗺️ Borough Filtering

**Q18.** Display `restaurant_id`, `name`, `borough`, and `cuisine` for restaurants in **Staten Island, Queens, Bronx, or Brooklyn**.
```js
db.restaurants.find({
  borough: {
    $in: ["Staten Island", "Queens", "Bronx", "Brooklyn"]
  }
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  borough: 1,
  cuisine: 1
})
```

**Q19.** Display the same fields for restaurants **not** in those four boroughs.
```js
db.restaurants.find({
  borough: {
    $nin: ["Staten Island", "Queens", "Bronx", "Brooklyn"]
  }
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  borough: 1,
  cuisine: 1
})
```

---

### 🔤 Name Pattern Matching (Regex)

**Q14.** Find `restaurant_id`, `name`, `borough`, and `cuisine` for restaurants whose name **starts with `'Wil'`**.
```js
db.restaurants.find({
  name: { $regex: /^Wil/ }
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  borough: 1,
  cuisine: 1
})
```

**Q15.** Same fields for restaurants whose name **ends with `'ces'`**.
```js
db.restaurants.find({
  name: { $regex: /ces$/ }
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  borough: 1,
  cuisine: 1
})
```

**Q16.** Same fields for restaurants whose name **contains `'Reg'`** anywhere.
```js
db.restaurants.find({
  name: { $regex: /Reg/ }
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  borough: 1,
  cuisine: 1
})
```

**Q31.** Find `name`, `borough`, `longitude`, `latitude`, and `cuisine` for restaurants with **`'mon'` anywhere** in the name.
```js
db.restaurants.find({
  name: { $regex: /mon/ }
}, {
  _id: 0,
  name: 1,
  borough: 1,
  "address.coord": 1,
  cuisine: 1
})
```

**Q32.** Same fields for restaurants whose name **begins with `'Mad'`**.
```js
db.restaurants.find({
  name: { $regex: /^Mad/ }
}, {
  _id: 0,
  name: 1,
  borough: 1,
  "address.coord": 1,
  cuisine: 1
})
```

---

### 🎯 Combined & Complex Conditions

**Q13.** Find restaurants that:
- Do **not** serve American cuisine
- Have a grade of **'A'**
- Are **not** in Brooklyn

Sort results by **cuisine in descending order**.
```js
db.restaurants.find({
  cuisine: { $ne: "American " },
  "grades.grade": "A",
  borough: { $ne: "Brooklyn" }
}).sort({ cuisine: -1 })
```

**Q21.** Find `restaurant_id`, `name`, `borough`, and `cuisine` for restaurants that:
- Serve neither **American** nor **Chinese** cuisine, **OR**
- Have a name starting with **'Wil'**
```js
db.restaurants.find({
  $or: [
    { cuisine: { $nin: ["American ", "Chinese"] } },
    { name: { $regex: /^Wil/ } }
  ]
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  borough: 1,
  cuisine: 1
})
```

---

### 📅 Array & Date Queries

**Q22.** Find `restaurant_id`, `name`, and `grades` for restaurants that received:
- Grade **"A"**
- Score **11**
- On **`2014-08-11T00:00:00Z`**
```js
db.restaurants.find({
  grades: {
    $elemMatch: {
      grade: "A",
      score: 11,
      date: ISODate("2014-08-11T00:00:00Z")
    }
  }
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  grades: 1
})
```

**Q23.** Find `restaurant_id`, `name`, and `grades` where the **2nd element** of the grades array has:
- Grade **"A"**
- Score **9**
- Date **`2014-08-11T00:00:00Z`**
```js
db.restaurants.find({
  "grades.1.grade": "A",
  "grades.1.score": 9,
  "grades.1.date": ISODate("2014-08-11T00:00:00Z")
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  grades: 1
})
```

**Q24.** Find `restaurant_id`, `name`, `address`, and geo-location for restaurants where the **2nd element of the `coord` array** is **more than 42 and up to 52**.
```js
db.restaurants.find({
  "address.coord.1": { $gt: 42, $lte: 52 }
}, {
  _id: 0,
  restaurant_id: 1,
  name: 1,
  address: 1
})
```

---

### 📊 Sorting

**Q25.** List all restaurants sorted by **name ascending**.
```
db.restaurants.find({}).sort({ name: 1 })
```

**Q26.** List all restaurants sorted by **name descending**.
```
db.restaurants.find({}).sort({ name: -1 })
```

**Q27.** Sort by **cuisine ascending**, and within the same cuisine sort by **borough descending**.
```
db.restaurants.find({}).sort({
  cuisine: 1,
  borough: -1
})
```

---

### 🛠️ Miscellaneous

**Q28.** Check whether **all address documents** contain a `street` field.
```js
db.restaurants.find({
  "address.street": { $exists: true }
})
```

**Q29.** Select all documents where the `coord` field value is of type **Double**.
```js
db.restaurants.find({
  "address.coord": { $type: 1 }
})
```

---

## ✅ Tips & Reminders

- Use **projection** (second argument in `find()`) to include/exclude fields.
- Use **`$elemMatch`** when filtering inside arrays on multiple conditions.
- Use **dot notation** (e.g., `"grades.score"`, `"address.coord"`) to access nested fields.
- Use **`$regex`** for pattern matching on string fields.
- Use **`.sort()`**, **`.limit()`**, and **`.skip()`** for ordering and pagination.

---

*Happy querying! 🚀*