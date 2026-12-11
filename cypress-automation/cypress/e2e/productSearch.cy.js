describe("CY-001: nopCommerce Product Search", () => {
  beforeEach(() => {
    cy.fixture("searchData").as("searchData");
  });

  it("should search for a product and display relevant search results", function () {
    const { keyword, expectedMatch } = this.searchData;

    // 1. Open the nopCommerce website
    cy.visit("/");

    // 2-4. Locate the product search field, enter keyword, and submit the search
    cy.searchProduct(keyword);

    // 5. Verify that relevant search results are displayed
    cy.url().should("include", "/search");
    cy.get(".product-item").should("have.length.greaterThan", 0);
    cy.get(".product-item .product-title a")
      .first()
      .invoke("text")
      .then((text) => {
        expect(text.toLowerCase()).to.include(expectedMatch);
      });
  });
});
