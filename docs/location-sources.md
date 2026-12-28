# Location data sources

Scope decision: **all 36 districts of Maharashtra and all their talukas** are seeded (migration `V6__seed_locations.sql`).
Localities (villages) are **not** seeded. The PDF allows skipping them. The locality dropdown stays empty and the profile field is optional.

## Primary source: Local Government Directory (LGD), Government of India

- Site: https://lgdirectory.gov.in/downloadDirectory.do (Download Directory)
- Files: "All Districts of a State" and "All Sub-Districts of a State", state Maharashtra (State Code 27)
- Downloaded on: 27 December 2026
- Content: 36 districts and 358 sub-districts (talukas), each with an official LGD code, English and Marathi name

## Second source (cross-check): official district websites, accessed 27 December 2026

District list and division grouping: https://www.maharashtra.gov.in/Site/1529/Districts (Government of Maharashtra): 36 districts in six revenue divisions.

| District | Taluka page | Talukas on the site |
|---|---|---|
| Pune | https://pune.gov.in/तालुके/ | 16 |
| Nashik | https://nashik.gov.in (About the district, Administrative structure) | 15 |
| Dhule | https://dhule.gov.in/तहसील-2/ | 4 |
| Jalgaon | https://jalgaon.gov.in (tehsil table) | 15 |
| Nandurbar | https://nandurbar.gov.in/तहसील-माहिती/ | 6 |
| Kolhapur | https://kolhapur.gov.in/en/tehsil/ | 12 |
| Satara | https://satara.gov.in/en/tehsil/ | 11 |
| Solapur | https://solapur.gov.in/en/tehsil-map/ | 11 (the page also lists "Mandrup (Appar Tahsil)", an extra office, not counted; the page heading says 11) |
| Sangli | https://sangli.nic.in/तहसिल/ | 10 (the page also lists three "अप्पर" upper offices, not counted) |

## Differences found and how we handled them

1. **Pune.** The district website lists 16 talukas. LGD has 14. The district site has two more talukas, **Pimpri Chinchwad** and **Loni Kalbhor**, which we added. LGD names a taluka **Rajgad**, which the district website still calls **Velhe** (वेल्हा). We store it as **Rajgad (Velhe)**. Pune therefore has 16 talukas, and the total is 360 (LGD 358 plus 2).
2. **Mumbai (city district).** LGD lists no talukas for it. The taluka dropdown is empty for Mumbai, so the taluka field must stay optional.
3. **Spelling.** English names follow LGD (for example Karvir, Purandhar, Shahade). They are the official transliterations.
4. **Other districts** were not checked against their own websites. If a district has recently created new talukas, add them with a new migration.

## Pilot districts

None. All 36 districts are available.

## Districts and taluka counts (as seeded)

| No. | District | Talukas | Cross-check |
|---|---|---|---|
| 1 | Ahilyanagar | 14 |  |
| 2 | Akola | 7 |  |
| 3 | Amravati | 14 |  |
| 4 | Beed | 11 |  |
| 5 | Bhandara | 7 |  |
| 6 | Buldhana | 13 |  |
| 7 | Chandrapur | 15 |  |
| 8 | Chhatrapati Sambhajinagar | 9 |  |
| 9 | Dharashiv | 8 |  |
| 10 | Dhule | 4 | matches district site |
| 11 | Gadchiroli | 12 |  |
| 12 | Gondia | 8 |  |
| 13 | Hingoli | 5 |  |
| 14 | Jalgaon | 15 | matches district site |
| 15 | Jalna | 8 |  |
| 16 | Kolhapur | 12 | matches district site |
| 17 | Latur | 10 |  |
| 18 | Mumbai | 0 |  |
| 19 | Mumbai Suburban | 3 |  |
| 20 | Nagpur | 14 |  |
| 21 | Nanded | 16 |  |
| 22 | Nandurbar | 6 | matches district site |
| 23 | Nashik | 15 | matches district site |
| 24 | Palghar | 8 |  |
| 25 | Parbhani | 9 |  |
| 26 | Pune | 16 | matches district site |
| 27 | Raigad | 15 |  |
| 28 | Ratnagiri | 9 |  |
| 29 | Sangli | 10 | matches district site |
| 30 | Satara | 11 | matches district site |
| 31 | Sindhudurg | 8 |  |
| 32 | Solapur | 11 | matches district site |
| 33 | Thane | 7 |  |
| 34 | Wardha | 8 |  |
| 35 | Washim | 6 |  |
| 36 | Yavatmal | 16 |  |

Total: 36 districts, 360 talukas.