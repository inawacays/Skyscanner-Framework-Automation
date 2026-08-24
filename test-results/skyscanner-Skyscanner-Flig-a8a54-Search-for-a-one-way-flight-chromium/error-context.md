# Instructions

- Following Playwright test failed.
- Explain why, be concise, respect Playwright best practices.
- Provide a snippet of code with the fix, if possible.

# Test info

- Name: skyscanner.spec.js >> Skyscanner Flight Search >> Search for a one-way flight
- Location: tests/skyscanner.spec.js:246:3

# Error details

```
TimeoutError: page.waitForURL: Timeout 30000ms exceeded.
=========================== logs ===========================
waiting for navigation until "load"
============================================================
```

# Page snapshot

```yaml
- generic [ref=e1]:
  - generic [ref=e5]:
    - main [ref=e6]:
      - heading [level=1] [ref=e7]: Compare and book cheap flights from anywhere, to everywhere
      - generic [ref=e9]:
        - generic [ref=e11]:
          - link "Skyscanner home" [ref=e12] [cursor=pointer]:
            - /url: /
          - generic [ref=e15]:
            - link "Help" [ref=e17] [cursor=pointer]:
              - /url: https://help.skyscanner.net/hc/en-us?skyCurrency=currency_usd&skyLanguage=lang_en&skyMarket=us_skyscanner
            - button "Regional settings" [ref=e20] [cursor=pointer]
            - link "Saved flights, hotels, and cars" [ref=e24] [cursor=pointer]:
              - /url: /profile/saved
            - button "Log in or sign up" [ref=e27] [cursor=pointer]:
              - generic [ref=e30]: Log in
        - tablist [ref=e32]:
          - tab "Flights" [selected] [ref=e34] [cursor=pointer]
          - tab "Stays" [ref=e41] [cursor=pointer]
          - tab "Cars" [ref=e47] [cursor=pointer]
        - heading "Millions of cheap flights. One simple search." [level=2] [ref=e54]
        - generic [ref=e55]:
          - generic [ref=e56]:
            - generic [ref=e59]:
              - button "Select trip type, One way selected" [ref=e61] [cursor=pointer]:
                - generic [ref=e62]: One way
              - generic [ref=e66]: One way selected
            - tooltip "Bags To see flight options with baggage, please tell us your travel dates and destination. For now we'll base prices on an Economy search without baggage." [ref=e70]:
              - button "Bags" [disabled] [ref=e71]
          - generic [ref=e77]:
            - generic [ref=e80]:
              - group "origin" [ref=e81]:
                - generic [ref=e83]:
                  - generic [ref=e86] [cursor=pointer]:
                    - generic [ref=e87]: From
                    - generic [ref=e88]: Enter the city you're flying from, or choose from the options below
                    - combobox "Chicago, ChicagoUnited States (US)" [ref=e90]
                  - generic [ref=e91]: selected
                - generic [ref=e92]:
                  - checkbox "Add nearby airports" [ref=e93] [cursor=pointer]
                  - text: Add nearby airports
              - generic [ref=e94]:
                - checkbox "Direct flights" [ref=e95] [cursor=pointer]
                - text: Direct flights
            - generic [ref=e96]:
              - button "Swap origin and destination" [ref=e99]
              - group "destination" [ref=e107]:
                - generic [ref=e109]:
                  - generic [ref=e112] [cursor=pointer]:
                    - generic [ref=e113]: To
                    - generic [ref=e114]: . Enter your destination, or choose from the options below
                    - combobox "Everywhere" [ref=e116]
                  - generic [ref=e117]: Everywhere selected
                - generic [ref=e118]:
                  - checkbox "Add nearby airports" [ref=e119] [cursor=pointer]
                  - text: Add nearby airports
            - generic [ref=e120]:
              - button "Please select your departure date" [active] [ref=e123] [cursor=pointer]:
                - generic [ref=e124]: Depart
                - generic [ref=e125]: Add date
              - generic [ref=e129]:
                - generic [ref=e130]:
                  - generic [ref=e131]:
                    - generic [ref=e134]:
                      - button "Select trip type, One way selected" [ref=e136] [cursor=pointer]:
                        - generic [ref=e137]: One way
                      - generic [ref=e141]: One way selected
                    - tablist "Choose when to travel" [ref=e143]:
                      - tab "Specific dates" [selected] [ref=e144] [cursor=pointer]
                      - tab "Flexible dates" [ref=e146] [cursor=pointer]
                  - tabpanel "Specific dates" [ref=e148]:
                    - generic [ref=e149]:
                      - generic [ref=e150]:
                        - button "Previous month, July" [disabled] [ref=e151]
                        - button "Next month, October" [ref=e155] [cursor=pointer]
                      - generic [ref=e159]:
                        - generic [ref=e160]:
                          - heading "August" [level=2] [ref=e161]
                          - grid "August" [ref=e162]:
                            - row [ref=e164]:
                              - gridcell "Sunday" [ref=e165]: S
                              - gridcell "Monday" [ref=e166]: M
                              - gridcell "Tuesday" [ref=e167]: T
                              - gridcell "Wednesday" [ref=e168]: W
                              - gridcell "Thursday" [ref=e169]: T
                              - gridcell "Friday" [ref=e170]: F
                              - gridcell "Saturday" [ref=e171]: S
                            - rowgroup [ref=e172]:
                              - row [ref=e173]:
                                - gridcell [ref=e175]:
                                  - button [ref=e176]: "26"
                                - gridcell [ref=e178]:
                                  - button [ref=e179]: "27"
                                - gridcell [ref=e181]:
                                  - button [ref=e182]: "28"
                                - gridcell [ref=e184]:
                                  - button [ref=e185]: "29"
                                - gridcell [ref=e187]:
                                  - button [ref=e188]: "30"
                                - gridcell [ref=e190]:
                                  - button [ref=e191]: "31"
                                - gridcell [ref=e193]:
                                  - button [ref=e194]: "1"
                              - row [ref=e195]:
                                - gridcell [ref=e197]:
                                  - button [ref=e198]: "2"
                                - gridcell [ref=e200]:
                                  - button [ref=e201]: "3"
                                - gridcell [ref=e203]:
                                  - button [ref=e204]: "4"
                                - gridcell [ref=e206]:
                                  - button [ref=e207]: "5"
                                - gridcell [ref=e209]:
                                  - button [ref=e210]: "6"
                                - gridcell [ref=e212]:
                                  - button [ref=e213]: "7"
                                - gridcell [ref=e215]:
                                  - button [ref=e216]: "8"
                              - row [ref=e217]:
                                - gridcell [ref=e219]:
                                  - button [ref=e220]: "9"
                                - gridcell [ref=e222]:
                                  - button [ref=e223]: "10"
                                - gridcell [ref=e225]:
                                  - button [ref=e226]: "11"
                                - gridcell [ref=e228]:
                                  - button [ref=e229]: "12"
                                - gridcell [ref=e231]:
                                  - button [ref=e232]: "13"
                                - gridcell [ref=e234]:
                                  - button [ref=e235]: "14"
                                - gridcell [ref=e237]:
                                  - button [ref=e238]: "15"
                              - row [ref=e239]:
                                - gridcell [ref=e241]:
                                  - button [ref=e242]: "16"
                                - gridcell [ref=e244]:
                                  - button [ref=e245]: "17"
                                - gridcell [ref=e247]:
                                  - button [ref=e248]: "18"
                                - gridcell [ref=e250]:
                                  - button [ref=e251]: "19"
                                - gridcell [ref=e253]:
                                  - button [ref=e254]: "20"
                                - gridcell [ref=e256]:
                                  - button [ref=e257]: "21"
                                - gridcell [ref=e259]:
                                  - button [ref=e260]: "22"
                              - row [ref=e261]:
                                - gridcell [ref=e263]:
                                  - button "Sunday, August 23, 2026. Select as departure date" [ref=e264] [cursor=pointer]: "23"
                                - gridcell [ref=e266]:
                                  - button "Monday, August 24, 2026. Select as departure date" [ref=e267] [cursor=pointer]: "24"
                                - gridcell [ref=e269]:
                                  - button "Tuesday, August 25, 2026. Select as departure date" [ref=e270] [cursor=pointer]: "25"
                                - gridcell [ref=e272]:
                                  - button "Wednesday, August 26, 2026. Select as departure date" [ref=e273] [cursor=pointer]: "26"
                                - gridcell [ref=e275]:
                                  - button "Thursday, August 27, 2026. Select as departure date" [ref=e276] [cursor=pointer]: "27"
                                - gridcell [ref=e278]:
                                  - button "Friday, August 28, 2026. Select as departure date" [ref=e279] [cursor=pointer]: "28"
                                - gridcell [ref=e281]:
                                  - button "Saturday, August 29, 2026. Select as departure date" [ref=e282] [cursor=pointer]: "29"
                              - row [ref=e283]:
                                - gridcell [ref=e285]:
                                  - button "Sunday, August 30, 2026. Select as departure date" [ref=e286] [cursor=pointer]: "30"
                                - gridcell [ref=e288]:
                                  - button "Monday, August 31, 2026. Select as departure date" [ref=e289] [cursor=pointer]: "31"
                                - gridcell [ref=e291]:
                                  - button [ref=e292]: "1"
                                - gridcell [ref=e294]:
                                  - button [ref=e295]: "2"
                                - gridcell [ref=e297]:
                                  - button [ref=e298]: "3"
                                - gridcell [ref=e300]:
                                  - button [ref=e301]: "4"
                                - gridcell [ref=e303]:
                                  - button [ref=e304]: "5"
                        - generic [ref=e305]:
                          - heading "September" [level=2] [ref=e306]
                          - grid "September" [ref=e307]:
                            - row [ref=e309]:
                              - gridcell "Sunday" [ref=e310]: S
                              - gridcell "Monday" [ref=e311]: M
                              - gridcell "Tuesday" [ref=e312]: T
                              - gridcell "Wednesday" [ref=e313]: W
                              - gridcell "Thursday" [ref=e314]: T
                              - gridcell "Friday" [ref=e315]: F
                              - gridcell "Saturday" [ref=e316]: S
                            - rowgroup [ref=e317]:
                              - row [ref=e318]:
                                - gridcell [ref=e320]:
                                  - button [ref=e321]: "30"
                                - gridcell [ref=e323]:
                                  - button [ref=e324]: "31"
                                - gridcell [ref=e326]:
                                  - button "Tuesday, September 1, 2026. Select as departure date" [ref=e327] [cursor=pointer]: "1"
                                - gridcell [ref=e329]:
                                  - button "Wednesday, September 2, 2026. Select as departure date" [ref=e330] [cursor=pointer]: "2"
                                - gridcell [ref=e332]:
                                  - button "Thursday, September 3, 2026. Select as departure date" [ref=e333] [cursor=pointer]: "3"
                                - gridcell [ref=e335]:
                                  - button "Friday, September 4, 2026. Select as departure date" [ref=e336] [cursor=pointer]: "4"
                                - gridcell [ref=e338]:
                                  - button "Saturday, September 5, 2026. Select as departure date" [ref=e339] [cursor=pointer]: "5"
                              - row [ref=e340]:
                                - gridcell [ref=e342]:
                                  - button "Sunday, September 6, 2026. Select as departure date" [ref=e343] [cursor=pointer]: "6"
                                - gridcell [ref=e345]:
                                  - button "Monday, September 7, 2026. Select as departure date" [ref=e346] [cursor=pointer]: "7"
                                - gridcell [ref=e348]:
                                  - button "Tuesday, September 8, 2026. Select as departure date" [ref=e349] [cursor=pointer]: "8"
                                - gridcell [ref=e351]:
                                  - button "Wednesday, September 9, 2026. Select as departure date" [ref=e352] [cursor=pointer]: "9"
                                - gridcell [ref=e354]:
                                  - button "Thursday, September 10, 2026. Select as departure date" [ref=e355] [cursor=pointer]: "10"
                                - gridcell [ref=e357]:
                                  - button "Friday, September 11, 2026. Select as departure date" [ref=e358] [cursor=pointer]: "11"
                                - gridcell [ref=e360]:
                                  - button "Saturday, September 12, 2026. Select as departure date" [ref=e361] [cursor=pointer]: "12"
                              - row [ref=e362]:
                                - gridcell [ref=e364]:
                                  - button "Sunday, September 13, 2026. Select as departure date" [ref=e365] [cursor=pointer]: "13"
                                - gridcell [ref=e367]:
                                  - button "Monday, September 14, 2026. Select as departure date" [ref=e368] [cursor=pointer]: "14"
                                - gridcell [ref=e370]:
                                  - button "Tuesday, September 15, 2026. Select as departure date" [ref=e371] [cursor=pointer]: "15"
                                - gridcell [ref=e373]:
                                  - button "Wednesday, September 16, 2026. Select as departure date" [ref=e374] [cursor=pointer]: "16"
                                - gridcell [ref=e376]:
                                  - button "Thursday, September 17, 2026. Select as departure date" [ref=e377] [cursor=pointer]: "17"
                                - gridcell [ref=e379]:
                                  - button "Friday, September 18, 2026. Select as departure date" [ref=e380] [cursor=pointer]: "18"
                                - gridcell [ref=e382]:
                                  - button "Saturday, September 19, 2026. Select as departure date" [ref=e383] [cursor=pointer]: "19"
                              - row [ref=e384]:
                                - gridcell [ref=e386]:
                                  - button "Sunday, September 20, 2026. Select as departure date" [ref=e387] [cursor=pointer]: "20"
                                - gridcell [ref=e389]:
                                  - button "Monday, September 21, 2026. Select as departure date" [ref=e390] [cursor=pointer]: "21"
                                - gridcell [ref=e392]:
                                  - button "Tuesday, September 22, 2026. Select as departure date" [ref=e393] [cursor=pointer]: "22"
                                - gridcell [ref=e395]:
                                  - button "Wednesday, September 23, 2026. Select as departure date" [ref=e396] [cursor=pointer]: "23"
                                - gridcell [ref=e398]:
                                  - button "Thursday, September 24, 2026. Select as departure date" [ref=e399] [cursor=pointer]: "24"
                                - gridcell [ref=e401]:
                                  - button "Friday, September 25, 2026. Select as departure date" [ref=e402] [cursor=pointer]: "25"
                                - gridcell [ref=e404]:
                                  - button "Saturday, September 26, 2026. Select as departure date" [ref=e405] [cursor=pointer]: "26"
                              - row [ref=e406]:
                                - gridcell [ref=e408]:
                                  - button "Sunday, September 27, 2026. Select as departure date" [ref=e409] [cursor=pointer]: "27"
                                - gridcell [ref=e411]:
                                  - button "Monday, September 28, 2026. Select as departure date" [ref=e412] [cursor=pointer]: "28"
                                - gridcell [ref=e414]:
                                  - button "Tuesday, September 29, 2026. Select as departure date" [ref=e415] [cursor=pointer]: "29"
                                - gridcell [ref=e417]:
                                  - button "Wednesday, September 30, 2026. Select as departure date" [ref=e418] [cursor=pointer]: "30"
                                - gridcell [ref=e420]:
                                  - button [ref=e421]: "1"
                                - gridcell [ref=e423]:
                                  - button [ref=e424]: "2"
                                - gridcell [ref=e426]:
                                  - button [ref=e427]: "3"
                - generic [ref=e429]:
                  - generic [ref=e430]: Select a departure date
                  - button "Apply" [ref=e432] [cursor=pointer]
            - generic [ref=e434]:
              - button "Travelers and cabin class 1 Adult, Economy" [ref=e436] [cursor=pointer]:
                - generic [ref=e437]: Travelers and cabin class
                - generic [ref=e439]: 1 Adult, Economy
              - generic [ref=e440]: Travelers and cabin class, 1 Adult, Economy
              - generic [ref=e443]:
                - checkbox "Add a place to stay" [checked] [ref=e444] [cursor=pointer]
                - text: Add a place to stay
            - button "Search" [ref=e446] [cursor=pointer]
      - generic [ref=e447]:
        - generic [ref=e450]:
          - link "AI search" [ref=e452] [cursor=pointer]:
            - /url: /explore-ai
          - link "Stays" [ref=e456] [cursor=pointer]:
            - /url: https://www.skyscanner.com/hotels
          - link "Cars" [ref=e460] [cursor=pointer]:
            - /url: https://www.skyscanner.com/car-rental
          - link "Explore everywhere" [ref=e464] [cursor=pointer]:
            - /url: "#"
        - link "Not sure when to book?. Our latest fare analysis can help you decide.. Learn more" [ref=e470] [cursor=pointer]:
          - generic [ref=e472]:
            - heading [level=2] [ref=e473]: Not sure when to book?
            - paragraph [ref=e474]: Our latest fare analysis can help you decide.
            - button [ref=e475]: Learn more
        - generic [ref=e476]:
          - generic [ref=e477]:
            - generic [ref=e478]:
              - heading "Booking flights with Skyscanner" [level=2] [ref=e480]
              - generic [ref=e481]:
                - generic [ref=e483]:
                  - button [ref=e486] [cursor=pointer]:
                    - heading "How does Skyscanner work?" [level=3] [ref=e489]
                  - button [ref=e496] [cursor=pointer]:
                    - heading "How can I find the cheapest flight using Skyscanner?" [level=3] [ref=e499]
                  - button [ref=e506] [cursor=pointer]:
                    - heading "Where should I book a flight to right now?" [level=3] [ref=e509]
                  - button [ref=e516] [cursor=pointer]:
                    - heading "Do I book my flight with Skyscanner?" [level=3] [ref=e519]
                  - button [ref=e526] [cursor=pointer]:
                    - heading "What happens after I’ve booked my flight?" [level=3] [ref=e529]
                - generic [ref=e535]:
                  - button [ref=e538] [cursor=pointer]:
                    - heading "Does Skyscanner do hotels too?" [level=3] [ref=e541]
                  - button [ref=e548] [cursor=pointer]:
                    - heading "What about car rentals?" [level=3] [ref=e551]
                  - button [ref=e558] [cursor=pointer]:
                    - heading "What’s a Price Alert?" [level=3] [ref=e561]
                  - button [ref=e568] [cursor=pointer]:
                    - heading "Can I book a flexible flight ticket?" [level=3] [ref=e571]
                  - button [ref=e578] [cursor=pointer]:
                    - heading "Can I book flights that emit less CO₂?" [level=3] [ref=e581]
            - button [ref=e589] [cursor=pointer]:
              - heading "Our international sites" [level=3] [ref=e592]
          - generic [ref=e597]:
            - heading "Start planning your adventure" [level=3] [ref=e599]
            - generic [ref=e603]:
              - checkbox "More travel options" [checked] [ref=e604] [cursor=pointer]
              - checkbox "Airport" [ref=e605] [cursor=pointer]
              - checkbox "Country" [ref=e606] [cursor=pointer]
              - checkbox "City" [ref=e607] [cursor=pointer]
              - checkbox "Region" [ref=e608] [cursor=pointer]
            - generic [ref=e609]:
              - generic [ref=e610]:
                - link "Luxe Apartments Near Dubai Mall, Burj Khalifa - Pool, Gym, & Parking by Sojo Stay" [ref=e612] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/hotels/united-arab-emirates/dubai-hotels/luxe-apartments-near-dubai-mall%2c-burj-khalifa-pool%2c-gym%2c-%26-parking-by-sojo-stay/ht-212461079
                - link "Best Western Sainte-Maxime hotel deals" [ref=e614] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/hotels/france/sainte-maxime-hotels/ci-32032389/best-western/b-90718297
                - link "Cozy Place at Bamboo Bay Cebu" [ref=e616] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/hotels/philippines/cebu-hotels/cozy-place-at-bamboo-bay-cebu/ht-157025811
                - link "B&B La Garçonniere" [ref=e618] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/hotels/italy/salerno-hotels/b%26b-la-garconniere/ht-115416491
                - link "Chambres d'hôtes le Clos Marty" [ref=e620] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/hotels/france/sebrazac-hotels/chambres-d-hotes-le-clos-marty/ht-200738110
                - link "Keno's Apartment" [ref=e622] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/hotels/albania/sarande-hotels/keno-s-apartment/ht-205269080
                - link "Cheap hotels in Saint-Rome-de-Cernon" [ref=e624] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/hotels/france/saint-rome-de-cernon-hotels/ci-46085047
                - link "Hotel Rave" [ref=e626] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/hotels/germany/velen-hotels/hotel-rave/ht-139734778
                - link "Round-trip tickets from Kuwait to India" [ref=e628] [cursor=pointer]:
                  - /url: https://www.skyscanner.com/routes/kw/in/kuwait-to-india.html
              - generic [ref=e630]:
                - button "Previous page" [disabled] [ref=e631]
                - generic [ref=e636]:
                  - button "1"
                  - button "2" [ref=e637]
                  - button "3" [ref=e638]
                - button "Next page" [ref=e639] [cursor=pointer]
    - contentinfo [ref=e643]:
      - generic [ref=e644]:
        - button "Regional settings. Language English (United States). US Dollar. Select to change." [ref=e647] [cursor=pointer]:
          - generic [ref=e648]:
            - text: United States·English (US)·
            - generic [ref=e649]:
              - generic [ref=e650]: $
              - text: USD
        - generic [ref=e651]:
          - link "Help" [ref=e652] [cursor=pointer]:
            - /url: https://help.skyscanner.net/hc/en-us?skyCurrency=currency_usd&skyLanguage=lang_en&skyMarket=us_skyscanner
          - link "Privacy Settings" [ref=e653] [cursor=pointer]:
            - /url: /privacy-settings
          - link "Log in" [ref=e654] [cursor=pointer]:
            - /url: /profile
        - generic [ref=e655]:
          - link "Privacy policy" [ref=e656] [cursor=pointer]:
            - /url: https://www.skyscanner.com/media/privacy-policy
          - link "Terms of service" [ref=e657] [cursor=pointer]:
            - /url: /terms-of-service
          - link "Company Details" [ref=e658] [cursor=pointer]:
            - /url: /company-details
          - link "Do Not Sell or Share My Personal Information" [ref=e659] [cursor=pointer]:
            - /url: /us/en-us/usd/media/privacy-policy#choices
        - generic [ref=e660]:
          - button "Explore" [ref=e663] [cursor=pointer]
          - button "Company" [ref=e672] [cursor=pointer]
          - button "Partners" [ref=e681] [cursor=pointer]
          - button "Trips" [ref=e690] [cursor=pointer]
          - button "International Sites" [ref=e699] [cursor=pointer]
      - generic [ref=e706]: © Skyscanner Ltd 2002 – 2026
  - status [ref=e708]
```

# Test source

```ts
  171 |         console.log(`[${groupLabel}] Clicking first matching element: "${text}"`);
  172 |         await anyCityElement.click({ timeout: 3000 });
  173 |         await page.waitForTimeout(1000);
  174 |       }
  175 |     } catch (e) {
  176 |       console.log(`[${groupLabel}] Could not find any element with "${cityName}"`);
  177 |     }
  178 |   }
  179 | }
  180 | 
  181 | /**
  182 |  * Helper to select departure date (30 days from now)
  183 |  */
  184 | async function selectDepartureDate(page) {
  185 |   try {
  186 |     // Click the departure date button
  187 |     const departButton = page.getByRole('button', { name: /Depart/i }).first();
  188 |     await departButton.click({ timeout: 5000 });
  189 |     await page.waitForTimeout(1000);
  190 | 
  191 |     // Calculate the departure date (30 days from now)
  192 |     const departureDate = new Date();
  193 |     departureDate.setDate(departureDate.getDate() + 30);
  194 |     const depDay = departureDate.getDate();
  195 |     const depMonth = departureDate.getMonth();
  196 |     const depYear = departureDate.getFullYear();
  197 | 
  198 |     // Try multiple locator strategies for the date cell
  199 |     const dateSelectors = [
  200 |       `[data-testid*="date"]:has-text("${depDay}")`,
  201 |       `[role="gridcell"]:has-text("${depDay}")`,
  202 |       `[aria-label*="${depMonth + 1}/${depDay}/${depYear}"]`,
  203 |       `[aria-label*="${depYear}-${String(depMonth + 1).padStart(2, '0')}-${String(depDay).padStart(2, '0')}"]`,
  204 |       `td:has-text("${depDay}")`,
  205 |       `button:has-text("${depDay}")`,
  206 |     ];
  207 | 
  208 |     let dateSelected = false;
  209 |     for (const selector of dateSelectors) {
  210 |       const dateCell = page.locator(selector).first();
  211 |       try {
  212 |         if (await dateCell.isVisible({ timeout: 2000 })) {
  213 |           await dateCell.click({ timeout: 3000 });
  214 |           await page.waitForTimeout(500);
  215 |           dateSelected = true;
  216 |           break;
  217 |         }
  218 |       } catch (e) {
  219 |         // Try next selector
  220 |       }
  221 |     }
  222 | 
  223 |     // Fallback: try clicking any visible day cell with the day number
  224 |     if (!dateSelected) {
  225 |       const dayCell = page.locator(`[role="gridcell"]`).filter({ hasText: String(depDay) }).first();
  226 |       await dayCell.click({ timeout: 3000 });
  227 |       await page.waitForTimeout(500);
  228 |       dateSelected = true;
  229 |     }
  230 | 
  231 |     // Close the date picker by clicking the Apply button
  232 |     if (dateSelected) {
  233 |       const applyButton = page.getByRole('button', { name: /Apply/i }).first();
  234 |       if (await applyButton.isVisible({ timeout: 2000 })) {
  235 |         await applyButton.click({ timeout: 3000 });
  236 |         await page.waitForTimeout(500);
  237 |       }
  238 |     }
  239 |   } catch (e) {
  240 |     // Date picker may not be needed
  241 |     console.log(`Date selection skipped: ${e.message}`);
  242 |   }
  243 | }
  244 | 
  245 | test.describe('Skyscanner Flight Search', () => {
  246 |   test('Search for a one-way flight', async ({ page }) => {
  247 |     await page.goto(BASE_URL);
  248 |     await page.waitForLoadState('domcontentloaded');
  249 |     await acceptCookies(page);
  250 | 
  251 |     // Wait for the search form to be ready
  252 |     await page.getByRole('button', { name: /Search/ }).first().waitFor({ state: 'visible', timeout: 15000 });
  253 | 
  254 |     // Select One way trip type
  255 |     await selectTripType(page, 'One way');
  256 | 
  257 |     // Enter departure
  258 |     await fillSearchInput(page, 'origin', 'Chicago');
  259 | 
  260 |     // Enter destination
  261 |     await fillSearchInput(page, 'destination', 'New York');
  262 | 
  263 |     // Select departure date
  264 |     await selectDepartureDate(page);
  265 | 
  266 |     // Click search (force click to handle any overlay)
  267 |     const searchButton = page.getByRole('button', { name: /Search/ }).first();
  268 |     await searchButton.click({ force: true });
  269 | 
  270 |     // Verify results page
> 271 |     await page.waitForURL(/.*\/flights\/results.*|.*\/transport\/flights.*/, { timeout: 30000 });
      |                ^ TimeoutError: page.waitForURL: Timeout 30000ms exceeded.
  272 |     await expect(page).toHaveURL(/.*flights.*/);
  273 |   });
  274 | 
  275 |   test('Search for a round-trip flight', async ({ page }) => {
  276 |     await page.goto(BASE_URL);
  277 |     await page.waitForLoadState('domcontentloaded');
  278 |     await acceptCookies(page);
  279 | 
  280 |     // Wait for the search form to be ready
  281 |     await page.getByRole('button', { name: /Search/ }).first().waitFor({ state: 'visible', timeout: 15000 });
  282 | 
  283 |     // Select Round trip
  284 |     await selectTripType(page, 'Roundtrip');
  285 | 
  286 |     // Enter departure
  287 |     await fillSearchInput(page, 'origin', 'London');
  288 | 
  289 |     // Enter destination
  290 |     await fillSearchInput(page, 'destination', 'Paris');
  291 | 
  292 |     // Select departure date
  293 |     await selectDepartureDate(page);
  294 | 
  295 |     // Click search (force click to handle any overlay)
  296 |     const searchButton = page.getByRole('button', { name: /Search/ }).first();
  297 |     await searchButton.click({ force: true });
  298 | 
  299 |     // Verify results page
  300 |     await page.waitForURL(/.*\/flights\/results.*|.*\/transport\/flights.*/, { timeout: 30000 });
  301 |     await expect(page).toHaveURL(/.*flights.*/);
  302 |   });
  303 | });
  304 | 
  305 | test.describe('Skyscanner Home Page', () => {
  306 |   test('Home page loads successfully', async ({ page }) => {
  307 |     await page.goto(BASE_URL);
  308 |     await acceptCookies(page);
  309 | 
  310 |     // Verify page title
  311 |     await expect(page).toHaveTitle(/Skyscanner/);
  312 | 
  313 |     // Verify search form is visible
  314 |     const searchForm = page.locator('form, [data-testid*="search"], [role="search"]').first();
  315 |     await expect(searchForm).toBeVisible({ timeout: 15000 });
  316 |   });
  317 | });
```