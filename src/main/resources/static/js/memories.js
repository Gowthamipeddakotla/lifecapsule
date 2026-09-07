const searchInput = document.getElementById("searchInput");
const categoryFilter = document.getElementById("categoryFilter");
const cards = document.querySelectorAll(".capsule-card");
const emptyState = document.getElementById("emptyState");

function filterCapsules() {

    const searchText =
        searchInput.value.toLowerCase();

    const selectedCategory =
        categoryFilter.value;

    let visibleCards = 0;

    cards.forEach(card => {

        const title =
            card.querySelector("h2")
                .textContent
                .toLowerCase();

        const category =
            card.dataset.category;

        const matchesSearch =
            title.includes(searchText);

        const matchesCategory =
            selectedCategory === "all" ||
            category === selectedCategory;

        if (matchesSearch && matchesCategory) {

            card.style.display = "block";

            visibleCards++;

        } else {

            card.style.display = "none";

        }

    });

    if (visibleCards === 0) {

        emptyState.style.display = "block";

    } else {

        emptyState.style.display = "none";

    }
}


searchInput.addEventListener(
    "input",
    filterCapsules
);


categoryFilter.addEventListener(
    "change",
    filterCapsules
);