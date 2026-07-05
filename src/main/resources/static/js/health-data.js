// Data for Health Hub

const categories = [
    { id: "iron", title: "Iron Rich Foods", icon: "🥬", desc: "Rebuild your red blood cells before and after donating.", tags: ["before", "after"] },
    { id: "vitc", title: "Vitamin C", icon: "🍊", desc: "Helps your body absorb plant-based iron efficiently.", tags: ["before", "after"] },
    { id: "protein", title: "Protein Rich", icon: "🥚", desc: "Essential for tissue repair and energy recovery.", tags: ["after"] },
    { id: "calcium", title: "Calcium", icon: "🥛", desc: "Donating blood can lower calcium levels briefly. Replenish it!", tags: ["after"] },
    { id: "hydrate", title: "Hydration", icon: "💧", desc: "Crucial to prevent dizziness and replace lost blood volume.", tags: ["before", "after"] },
    { id: "avoid", title: "Foods to Avoid", icon: "🚫", desc: "What NOT to eat before your donation appointment.", tags: ["avoid", "before"] },
    { id: "lifestyle", title: "Lifestyle Tips", icon: "🧘", desc: "General best practices for a healthy donor lifestyle.", tags: ["all"] }
];

const foods = [
    // Iron
    { cat: "iron", name: "Spinach", icon: "🍃", benefit: "Packed with non-heme iron and folate." },
    { cat: "iron", name: "Beetroot", icon: "🍠", benefit: "Boosts hemoglobin production naturally." },
    { cat: "iron", name: "Red Meat", icon: "🥩", benefit: "Provides easily absorbable heme iron." },
    { cat: "iron", name: "Lentils", icon: "🍲", benefit: "Excellent vegetarian source of iron and protein." },
    { cat: "iron", name: "Pumpkin Seeds", icon: "🎃", benefit: "A great iron-rich snack on the go." },
    
    // Vit C
    { cat: "vitc", name: "Oranges", icon: "🍊", benefit: "High in Vitamin C, aids iron absorption." },
    { cat: "vitc", name: "Strawberries", icon: "🍓", benefit: "Delicious antioxidant boost." },
    { cat: "vitc", name: "Bell Peppers", icon: "🫑", benefit: "Contains more Vit C than citrus fruits!" },
    { cat: "vitc", name: "Amla", icon: "🍈", benefit: "Indian gooseberry, a superfood for immunity." },

    // Protein
    { cat: "protein", name: "Eggs", icon: "🥚", benefit: "Complete protein for muscle and blood repair." },
    { cat: "protein", name: "Chicken Breast", icon: "🍗", benefit: "Lean protein to combat fatigue." },
    { cat: "protein", name: "Tofu", icon: "🫘", benefit: "Plant-based protein packed with calcium and iron." },
    { cat: "protein", name: "Almonds", icon: "🥜", benefit: "Healthy fats and protein for sustained energy." },

    // Calcium
    { cat: "calcium", name: "Milk", icon: "🥛", benefit: "Quick calcium replenishment." },
    { cat: "calcium", name: "Yogurt", icon: "🥣", benefit: "Great for gut health and calcium." },
    { cat: "calcium", name: "Cheese", icon: "🧀", benefit: "Concentrated source of dietary calcium." },

    // Hydration
    { cat: "hydrate", name: "Water", icon: "🚰", benefit: "Drink at least 500ml right before donating." },
    { cat: "hydrate", name: "Coconut Water", icon: "🥥", benefit: "Natural electrolytes to prevent fainting." },
    { cat: "hydrate", name: "Fruit Juices", icon: "🧃", benefit: "Restores blood sugar levels post-donation." },

    // Avoid
    { cat: "avoid", name: "Alcohol", icon: "🍺", benefit: "Dehydrates the body. Avoid 24hrs before." },
    { cat: "avoid", name: "Fatty Fast Food", icon: "🍔", benefit: "Interferes with infectious disease blood testing." },
    { cat: "avoid", name: "Caffeine", icon: "☕", benefit: "Acts as a diuretic; reduces hydration levels." },
    
    // Lifestyle
    { cat: "lifestyle", name: "Good Sleep", icon: "🛌", benefit: "Get 7-9 hours of sleep the night before." },
    { cat: "lifestyle", name: "Don't Fast", icon: "🍽️", benefit: "Eat a healthy, low-fat meal before donating." },
    { cat: "lifestyle", name: "Avoid Heavy Lifting", icon: "🏋️", benefit: "Rest your arm for 24 hours post-donation." }
];

document.addEventListener('DOMContentLoaded', () => {
    if (document.getElementById('category-grid')) {
        renderCategories('all');
    }
});

function renderCategories(filterTag) {
    const grid = document.getElementById('category-grid');
    grid.innerHTML = '';

    const filtered = filterTag === 'all' 
        ? categories 
        : categories.filter(c => c.tags.includes(filterTag));

    filtered.forEach(cat => {
        const div = document.createElement('div');
        div.className = 'category-card';
        div.onclick = () => openCategoryModal(cat.id);
        div.innerHTML = `
            <div class="category-icon">${cat.icon}</div>
            <h3 style="color: var(--text-primary); margin-bottom: 10px;">${cat.title}</h3>
            <p class="text-secondary" style="font-size: 0.9rem;">${cat.desc}</p>
        `;
        grid.appendChild(div);
    });
}

function filterBy(tag, event) {
    // Update active button state
    if (event) {
        document.querySelectorAll('.filter-btn').forEach(btn => btn.classList.remove('active'));
        event.target.classList.add('active');
    }
    renderCategories(tag);
}

function openCategoryModal(categoryId) {
    const category = categories.find(c => c.id === categoryId);
    if (!category) return;

    // Populate modal header
    document.getElementById('modal-icon').innerText = category.icon;
    document.getElementById('modal-title').innerText = category.title;
    document.getElementById('modal-desc').innerText = category.desc;

    // Populate foods
    const modalGrid = document.getElementById('modal-food-grid');
    modalGrid.innerHTML = '';

    const catFoods = foods.filter(f => f.cat === categoryId);
    
    catFoods.forEach(food => {
        const div = document.createElement('div');
        div.className = 'food-item';
        div.innerHTML = `
            <div class="emoji">${food.icon}</div>
            <h4>${food.name}</h4>
            <p>${food.benefit}</p>
            ${['iron', 'vitc', 'hydrate'].includes(categoryId) ? '<span class="badge badge-success" style="margin-top: 10px; font-size: 0.7rem;">Recommended</span>' : ''}
        `;
        modalGrid.appendChild(div);
    });

    toggleModal('category-modal');
}

function filterCategories() {
    const query = document.getElementById('food-search').value.toLowerCase();
    
    if (query.length === 0) {
        renderCategories('all');
        return;
    }

    // Find any foods that match the query
    const matchingFoods = foods.filter(f => f.name.toLowerCase().includes(query) || f.benefit.toLowerCase().includes(query));
    // Find the category IDs of those foods
    const matchingCatIds = matchingFoods.map(f => f.cat);
    
    // Also find categories that match the query directly
    const matchingCategories = categories.filter(c => 
        c.title.toLowerCase().includes(query) || 
        c.desc.toLowerCase().includes(query) ||
        matchingCatIds.includes(c.id)
    );

    const grid = document.getElementById('category-grid');
    grid.innerHTML = '';

    if (matchingCategories.length === 0) {
        grid.innerHTML = '<p class="text-secondary" style="grid-column: 1/-1; text-align: center;">No results found for your search.</p>';
        return;
    }

    matchingCategories.forEach(cat => {
        const div = document.createElement('div');
        div.className = 'category-card';
        div.onclick = () => openCategoryModal(cat.id);
        div.innerHTML = `
            <div class="category-icon">${cat.icon}</div>
            <h3 style="color: var(--text-primary); margin-bottom: 10px;">${cat.title}</h3>
            <p class="text-secondary" style="font-size: 0.9rem;">${cat.desc}</p>
        `;
        grid.appendChild(div);
    });
}
