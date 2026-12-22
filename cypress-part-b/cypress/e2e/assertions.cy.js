describe('Assertions and Aliases', () => {

  beforeEach(() => {
    cy.visit('/');
    cy.get('[data-test="username"]').type('standard_user');
    cy.get('[data-test="password"]').type('secret_sauce');
    cy.get('[data-test="login-button"]').click();
  });

  it('Assertion 1: product title is visible', () => {
    cy.get('.title').should('be.visible');
  });

  it('Assertion 2: title has exact text', () => {
    cy.get('.title').should('have.text', 'Products');
  });

  it('Assertion 3: sort dropdown has correct data-test attribute', () => {
    cy.get('[data-test="product-sort-container"]').should('have.attr', 'data-test', 'product-sort-container');
  });

  it('Negative Assertion: error message does not exist on logged-in page', () => {
    cy.get('[data-test="error"]').should('not.exist');
  });

  it('Alias Practice: save cart icon as alias and reuse it', () => {
    cy.get('.shopping_cart_link').as('cartIcon');
    cy.get('@cartIcon').click();
    cy.url().should('include', '/cart.html');
  });

});

describe('Custom Command Test', () => {

  it('Custom Command: login using custom command instead of manual steps', () => {
    cy.login('standard_user', 'secret_sauce');
    cy.get('.title').should('have.text', 'Products');
  });

});