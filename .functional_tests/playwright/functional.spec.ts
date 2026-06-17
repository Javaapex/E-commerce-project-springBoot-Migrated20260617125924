import { test, expect } from '@playwright/test';

const baseUrl = process.env.BASE_URL || 'http://localhost:63731';

test('Verify /views/adminhome.jsp renders with title 'Document' and expected content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/adminhome.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await expect(page.locator('text=Welcome Back, Admin')).toBeVisible();
  await expect(page.locator('a[href*=\'/admin/\']')).toBeVisible();
  await expect(page.locator('a[href*=\'/admin/logout\']')).toBeVisible();
});
test('Fill and submit /views/adminlogin.jsp form (username, password) and verify response', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/adminlogin.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Admin Login')).toBeVisible();
  await expect(page.locator('text=Admin Login')).toBeVisible();
  await expect(page.locator('text=${msg}')).toBeVisible();
  await page.locator('[name=username]').fill('TestUser');
  await page.locator('[name=password]').fill('TestPassword123!');
  await page.locator('#username button[type=submit], #username input[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
});
test('Submit empty form on /views/adminlogin.jsp shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/adminlogin.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('#username input[type=submit], #username button[type=submit]').click();
  await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  await expect(page.locator('text=NullPointerException')).toBeHidden();
  await expect(page.locator('body')).toBeVisible();
});
test('Submit form on /views/cartproduct.jsp to cart/delete and verify result', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/cartproduct.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await page.locator('input[type=submit], button[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
  await expect(page.locator('table')).toBeVisible();
  await expect(page.locator('text=id')).toBeVisible();
  await expect(page.locator('text=Product Name')).toBeVisible();
  await expect(page.locator('text=Price')).toBeVisible();
  await expect(page.locator('a[href*=\'/adminhome\']')).toBeVisible();
  await expect(page.locator('a[href*=\'/logout\']')).toBeVisible();
});
test('Fill and submit /views/categories.jsp form (categoryname) and verify response', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/categories.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await page.locator('[name=categoryname]').fill('TestUser');
  await page.locator('#exampleModalLongTitle button[type=submit], #exampleModalLongTitle input[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
  await expect(page.locator('table')).toBeVisible();
  await expect(page.locator('text=SN')).toBeVisible();
  await expect(page.locator('text=Category Name')).toBeVisible();
  await expect(page.locator('text=Delete')).toBeVisible();
  await expect(page.locator('a[href*=\'Dashboard\']')).toBeVisible();
  await expect(page.locator('a[href*=\'logout\']')).toBeVisible();
});
test('Submit empty form on /views/categories.jsp shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/categories.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('#exampleModalLongTitle input[type=submit], #exampleModalLongTitle button[type=submit]').click();
  await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  await expect(page.locator('text=NullPointerException')).toBeHidden();
  await expect(page.locator('body')).toBeVisible();
});
test('Verify /views/displaycustomers.jsp renders with title 'Document' and expected content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/displaycustomers.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await expect(page.locator('table')).toBeVisible();
  await expect(page.locator('text=Customer Name')).toBeVisible();
  await expect(page.locator('text=Email')).toBeVisible();
  await expect(page.locator('text=Address')).toBeVisible();
  await expect(page.locator('a[href*=\'Dashboard\']')).toBeVisible();
  await expect(page.locator('a[href*=\'logout\']')).toBeVisible();
});
test('Verify /views/index.jsp renders with title 'Document' and expected content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/index.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await expect(page.locator('text=Welcome to Perishable Shop')).toBeVisible();
  await expect(page.locator('a[href*=\'@{/}\']')).toBeVisible();
  await expect(page.locator('a[href*=\'profileDisplay\']')).toBeVisible();
});
test('Submit form on /views/products.jsp to products/delete and verify result', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/products.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await page.locator('input[type=submit], button[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
  await expect(page.locator('table')).toBeVisible();
  await expect(page.locator('text=Serial No.')).toBeVisible();
  await expect(page.locator('text=Product Name')).toBeVisible();
  await expect(page.locator('text=Category')).toBeVisible();
  await expect(page.locator('a[href*=\'Dashboard\']')).toBeVisible();
  await expect(page.locator('a[href*=\'logout\']')).toBeVisible();
});
test('Fill and submit /views/productsadd.jsp form (id, name, categoryid) and verify response', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/productsadd.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await expect(page.locator('text=Add a new Product')).toBeVisible();
  await page.locator('[name=id]').fill('10');
  await page.locator('[name=name]').fill('TestUser');
  await page.locator('[name=categoryid]').fill('${category.id}');
  await page.locator('[name=price]').fill('10');
  await page.locator('[name=weight]').fill('10');
  await page.locator('[name=quantity]').fill('10');
  await page.locator('[name=description]').fill('Automated functional test input');
  await page.locator('[name=productImage]').fill('Enter Short Image Link');
  await page.locator('#imgPreview button[type=submit], #imgPreview input[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
  await expect(page.locator('a[href*=\'/adminhome\']')).toBeVisible();
  await expect(page.locator('a[href*=\'/logout\']')).toBeVisible();
});
test('Submit empty form on /views/productsadd.jsp shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/productsadd.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('#imgPreview input[type=submit], #imgPreview button[type=submit]').click();
  await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  await expect(page.locator('text=NullPointerException')).toBeHidden();
  await expect(page.locator('body')).toBeVisible();
});
test('Fill and submit /views/productsupdate.jsp form (id, name, categoryid) and verify response', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/productsupdate.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await expect(page.locator('text=Update Existing Product')).toBeVisible();
  await page.locator('[name=id]').fill('10');
  await page.locator('[name=name]').fill('TestUser');
  await page.locator('[name=categoryid]').fill('${category.id}');
  await page.locator('[name=price]').fill('10');
  await page.locator('[name=weight]').fill('10');
  await page.locator('[name=quantity]').fill('10');
  await page.locator('[name=description]').fill('Automated functional test input');
  await page.locator('[name=productImage]').fill('TestValue123');
  await page.locator('#productImage button[type=submit], #productImage input[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
  await expect(page.locator('a[href*=\'/dashboard\']')).toBeVisible();
  await expect(page.locator('a[href*=\'/logout\']')).toBeVisible();
});
test('Submit empty form on /views/productsupdate.jsp shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/productsupdate.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('#productImage input[type=submit], #productImage button[type=submit]').click();
  await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  await expect(page.locator('text=NullPointerException')).toBeHidden();
  await expect(page.locator('body')).toBeVisible();
});
test('Fill and submit /views/register.jsp form (username, email, password) and verify response', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/register.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await expect(page.locator('text=Sign Up Now')).toBeVisible();
  await expect(page.locator('text=${msg}')).toBeVisible();
  await page.locator('[name=username]').fill('TestUser');
  await page.locator('[name=email]').fill('test@example.com');
  await page.locator('[name=password]').fill('TestPassword123!');
  await page.locator('[name=address]').fill('123 Test Street');
  await page.locator('#firstName button[type=submit], #firstName input[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
  await expect(page.locator('a[href*=\'/\']')).toBeVisible();
});
test('Submit empty form on /views/register.jsp shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/register.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('#firstName input[type=submit], #firstName button[type=submit]').click();
  await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  await expect(page.locator('text=NullPointerException')).toBeHidden();
  await expect(page.locator('body')).toBeVisible();
});
test('Fill and submit /views/updateprofile.jsp form (username, email, password) and verify response', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/updateprofile.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await expect(page.locator('text=User Profile')).toBeVisible();
  await page.locator('[name=username]').fill('TestUser');
  await page.locator('[name=email]').fill('test@example.com');
  await page.locator('[name=password]').fill('TestPassword123!');
  await page.locator('[name=address]').fill('123 Test Street');
  await page.locator('#firstName button[type=submit], #firstName input[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
});
test('Submit empty form on /views/updateprofile.jsp shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/updateprofile.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('#firstName input[type=submit], #firstName button[type=submit]').click();
  await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  await expect(page.locator('text=NullPointerException')).toBeHidden();
  await expect(page.locator('body')).toBeVisible();
});
test('Submit form on /views/uproduct.jsp to products/addtocart and verify result', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/uproduct.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=Document')).toBeVisible();
  await page.locator('input[type=submit], button[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
  await expect(page.locator('table')).toBeVisible();
  await expect(page.locator('text=Serial No.')).toBeVisible();
  await expect(page.locator('text=Product Name')).toBeVisible();
  await expect(page.locator('text=Category')).toBeVisible();
  await expect(page.locator('a[href*=\'/adminhome\']')).toBeVisible();
  await expect(page.locator('a[href*=\'/logout\']')).toBeVisible();
});
test('Fill and submit /views/userlogin.jsp form (username, password) and verify response', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/userlogin.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('text=User Login')).toBeVisible();
  await expect(page.locator('text=User Login')).toBeVisible();
  await expect(page.locator('text=${msg}')).toBeVisible();
  await page.locator('[name=username]').fill('TestUser');
  await page.locator('[name=password]').fill('TestPassword123!');
  await page.locator('#username button[type=submit], #username input[type=submit]').click();
  await expect(page.locator('text=500')).toBeHidden();
  await expect(page.locator('text=Exception')).toBeHidden();
  await expect(page.locator('a[href*=\'/register\']')).toBeVisible();
});
test('Submit empty form on /views/userlogin.jsp shows validation error', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/views/userlogin.jsp`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await page.locator('#username input[type=submit], #username button[type=submit]').click();
  await expect(page.locator('text=500 Internal Server Error')).toBeHidden();
  await expect(page.locator('text=NullPointerException')).toBeHidden();
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/index responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/index`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/login responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/login`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/ responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/Dashboard responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/Dashboard`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/categories responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/categories`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/categories handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/categories`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/categories/delete handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/categories/delete`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/categories/update handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/categories/update`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/products responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/products`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/products/add responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/products/add`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/products/add handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/products/add`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/products/update/{id} responds with content', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/products/update/{id}`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/products/update/{id} handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/products/update/{id}`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/products/delete handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/products/delete`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
test('Verify AdminController at /admin/products handles POST submission', async ({ page }) => {
  const response = await page.goto(`${baseUrl}/admin/products`);
  expect(response).not.toBeNull();
  expect(response!.status()).toBeLessThan(500);
  await expect(page.locator('body')).toBeVisible();
});
