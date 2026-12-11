// Custom reusable Cypress commands for nopCommerce automation

Cypress.Commands.add("searchProduct", (keyword) => {
  cy.get("#small-searchterms")
    .should("be.visible")
    .clear()
    .type(keyword);
  cy.get("button.search-box-button").should("be.enabled").click();
});
