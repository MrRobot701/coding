window.onload = function () {
    for (link of document.querySelectorAll(".app-sidebar > ul.app-sidebar-menu > li > a"))
        link.addEventListener("click", switchActive);
    document.querySelector('a[href="#dashboard"]').click();
}

function switchActive(event) {
    event.preventDefault();
    document.querySelectorAll(".active").forEach(e => e.classList.remove("active"));
    let name = event.currentTarget.getAttribute("href").substr(1);
    let section = document.querySelector(".section[data-view-name=" + name + "]");
    event.currentTarget.parentElement.classList.add("active")
    if (!section)
        document.querySelector(".section[data-view-name=not_found]").classList.add("active")
    else
        section.classList.add("active")
}

function loadItems() {
    let products = Item.getMockItems();
    createViewFor(products);
    toggleButtons("invisible", "visible");
}

function clearView() {
    elementProducs = document.querySelector(".products");
    while (elementProducs.firstChild) {
        elementProducs.removeChild(elementProducs.lastChild);
    }
    toggleButtons("visible", "invisible");
}

function toggleButtons(className1, className2) {
    document.querySelectorAll("button." + className1).forEach(button => {
        button.classList.remove(className1);
        button.classList.add(className2);
    });
}

function createViewFor(products) {
    products.map(item => createItemViewNodesFor(item).item(0))
        .forEach(itemView => document
            .querySelector(".products")
            .appendChild(itemView)
        );
}

function createItemViewNodesFor(item) {
    htmlTemplate = '<div class="product"><div class="button-panel"><button onclick="editProduct()">Edit</button><button onclick="deleteProduct()">Delete Product</button></div><div class="product-image"><img src=""></div><div class="product-info"><h5 class="name">Winter Jacket</h5><h6 class="price">$99.99</h6><p class="description">Description</p></div></div>';
    viewNodes = createNodesFromHtml(htmlTemplate);
    for (view of viewNodes) {
        view.querySelector(".product-image img").setAttribute("src", "images/apple.png");
        view.querySelector(".name").innerHTML = item.name;
        view.querySelector(".price").innerHTML = item.price;
        view.querySelector(".description").innerHTML = item.description;
    }
    return viewNodes;
}

function createElement(elementName, className, attributes) {
    let element = document.createElement(elementName);
    if (className)
        element.classList.add(className);
    if (attributes)
        attributes.forEach(att => element.setAttribute(...att));
    return element;
}

function createNodesFromHtml(htmlString) {
    let div = document.createElement("div");
    div.innerHTML = htmlString.trim();
    if (div.hasChildNodes()) {
        return div.childNodes;
    }
}

class Item {
    constructor(id, name, price, description) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.description = description;
    }

    static getMockItems() {
        let items = []
        for (let i = 0; i < 10; i++)
            items.push(new this(i, "name" + i, "$" + i + ".0", "discription" + i));
        return items;
    }
}
