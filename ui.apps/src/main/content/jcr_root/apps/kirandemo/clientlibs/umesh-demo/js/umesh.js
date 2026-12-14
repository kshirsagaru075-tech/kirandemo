(function () {
    "use strict";

    document.addEventListener("DOMContentLoaded", function () {
        console.log("umesh.js loaded");

        var bioContainers = document.querySelectorAll(".container-orange, .container-yellow");

        bioContainers.forEach(function (container) {
            container.addEventListener("click", function () {
                console.log("Clicked:", this);
                this.classList.toggle("is-active");
            });
        });
    });
})();