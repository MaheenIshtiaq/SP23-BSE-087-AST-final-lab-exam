describe('Navigation Tests', () => {

    beforeEach(() => {
    cy.visit('/');
    cy.get('[data-test="username"]').type('standard_user');
    cy.get('[data-test="password"]').type('secret_sauce');
    cy.get('[data-test="login-button"]').click();
  });

  it('Navigation Test 1: menu link opens correct page', () => {
    cy.get('#react-burger-menu-btn').click();
    cy.get('[data-test="inventory-sidebar-link"]').click();
    cy.url().should('include', '/inventory.html');
    cy.get('.title').should('have.text', 'Products');
  });

  it('Navigation Test 2: visiting two pages shows correct headings', () => {
    cy.get('.title').should('have.text', 'Products');

    cy.get('.shopping_cart_link').click();
    cy.url().should('include', '/cart.html');
    cy.get('.title').should('have.text', 'Your Cart');
  });

});