-- V6: seed the location hierarchy for Maharashtra (state, districts, talukas).
--
-- Sources (accessed 27 December 2026):
--   1. Local Government Directory (LGD), Government of India, https://lgdirectory.gov.in/downloadDirectory.do
--      "All Districts of a State" and "All Sub-Districts of a State", state Maharashtra (code 27):
--      36 districts and 358 sub-districts (talukas).
--   2. Pune district official website, https://pune.gov.in/तालुके/ : lists 16 talukas. It has two
--      talukas that the LGD file did not have yet (Pimpri Chinchwad, Loni Kalbhor) and still calls the
--      taluka that LGD names Rajgad by its old name Velhe. We keep both names: "Rajgad (Velhe)".
--   Cross-check against the official district websites of Nashik, Dhule, Jalgaon, Nandurbar,
--   Kolhapur, Satara, Solapur and Sangli: the taluka counts match LGD exactly.
--
-- Result: 1 state, 36 districts, 360 talukas.
-- Localities (villages) are not seeded. The locality dropdown stays empty and that profile field is optional.
-- Mumbai (the city district) has no talukas in the official data. Users there simply skip the taluka.
--
-- Names are the official English names. To fix or add something later, write a NEW migration.
-- Never edit this file once it has run.

INSERT INTO states (name) VALUES ('Maharashtra');

-- ---------- districts (36) ----------
INSERT INTO districts (name, state_id) SELECT 'Ahilyanagar', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Akola', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Amravati', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Beed', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Bhandara', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Buldhana', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Chandrapur', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Chhatrapati Sambhajinagar', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Dharashiv', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Dhule', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Gadchiroli', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Gondia', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Hingoli', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Jalgaon', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Jalna', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Kolhapur', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Latur', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Mumbai', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Mumbai Suburban', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Nagpur', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Nanded', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Nandurbar', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Nashik', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Palghar', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Parbhani', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Pune', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Raigad', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Ratnagiri', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Sangli', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Satara', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Sindhudurg', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Solapur', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Thane', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Wardha', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Washim', id FROM states WHERE name = 'Maharashtra';
INSERT INTO districts (name, state_id) SELECT 'Yavatmal', id FROM states WHERE name = 'Maharashtra';

-- ---------- talukas ----------

-- Ahilyanagar (14)
INSERT INTO talukas (name, district_id) SELECT 'Akole', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Jamkhed', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Karjat', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Kopargaon', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Nagar', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Nevasa', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Parner', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Pathardi', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Rahta', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Rahuri', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Sangamner', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Shevgaon', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Shrigonda', id FROM districts WHERE name = 'Ahilyanagar';
INSERT INTO talukas (name, district_id) SELECT 'Shrirampur', id FROM districts WHERE name = 'Ahilyanagar';

-- Akola (7)
INSERT INTO talukas (name, district_id) SELECT 'Akola', id FROM districts WHERE name = 'Akola';
INSERT INTO talukas (name, district_id) SELECT 'Akot', id FROM districts WHERE name = 'Akola';
INSERT INTO talukas (name, district_id) SELECT 'Balapur', id FROM districts WHERE name = 'Akola';
INSERT INTO talukas (name, district_id) SELECT 'Barshitakli', id FROM districts WHERE name = 'Akola';
INSERT INTO talukas (name, district_id) SELECT 'Murtijapur', id FROM districts WHERE name = 'Akola';
INSERT INTO talukas (name, district_id) SELECT 'Patur', id FROM districts WHERE name = 'Akola';
INSERT INTO talukas (name, district_id) SELECT 'Telhara', id FROM districts WHERE name = 'Akola';

-- Amravati (14)
INSERT INTO talukas (name, district_id) SELECT 'Achalpur', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Amravati', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Anjangaon Surji', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Bhatkuli', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Chandur Railway', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Chandurbazar', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Chikhaldara', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Daryapur', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Dhamangaon Railway', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Dharni', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Morshi', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Nandgaon-Khandeshwar', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Tiosa', id FROM districts WHERE name = 'Amravati';
INSERT INTO talukas (name, district_id) SELECT 'Warud', id FROM districts WHERE name = 'Amravati';

-- Beed (11)
INSERT INTO talukas (name, district_id) SELECT 'Ambejogai', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Ashti', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Beed', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Dharur', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Georai', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Kaij', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Majalgaon', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Parli', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Patoda', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Shirur (Kasar)', id FROM districts WHERE name = 'Beed';
INSERT INTO talukas (name, district_id) SELECT 'Wadwani', id FROM districts WHERE name = 'Beed';

-- Bhandara (7)
INSERT INTO talukas (name, district_id) SELECT 'Bhandara', id FROM districts WHERE name = 'Bhandara';
INSERT INTO talukas (name, district_id) SELECT 'Lakhandur', id FROM districts WHERE name = 'Bhandara';
INSERT INTO talukas (name, district_id) SELECT 'Lakhani', id FROM districts WHERE name = 'Bhandara';
INSERT INTO talukas (name, district_id) SELECT 'Mohadi', id FROM districts WHERE name = 'Bhandara';
INSERT INTO talukas (name, district_id) SELECT 'Pauni', id FROM districts WHERE name = 'Bhandara';
INSERT INTO talukas (name, district_id) SELECT 'Sakoli', id FROM districts WHERE name = 'Bhandara';
INSERT INTO talukas (name, district_id) SELECT 'Tumsar', id FROM districts WHERE name = 'Bhandara';

-- Buldhana (13)
INSERT INTO talukas (name, district_id) SELECT 'Buldana', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Chikhli', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Deolgaon Raja', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Jalgaon (Jamod)', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Khamgaon', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Lonar', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Malkapur', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Mehkar', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Motala', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Nandura', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Sangrampur', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Shegaon', id FROM districts WHERE name = 'Buldhana';
INSERT INTO talukas (name, district_id) SELECT 'Sindkhed Raja', id FROM districts WHERE name = 'Buldhana';

-- Chandrapur (15)
INSERT INTO talukas (name, district_id) SELECT 'Ballarpur', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Bhadravati', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Brahmapuri', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Chandrapur', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Chimur', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Gondpipri', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Jiwati', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Korpana', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Mul', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Nagbhid', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Pombhurna', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Rajura', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Sawali', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Sindewahi', id FROM districts WHERE name = 'Chandrapur';
INSERT INTO talukas (name, district_id) SELECT 'Warora', id FROM districts WHERE name = 'Chandrapur';

-- Chhatrapati Sambhajinagar (9)
INSERT INTO talukas (name, district_id) SELECT 'Chhatrapati Sambhajinagar', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';
INSERT INTO talukas (name, district_id) SELECT 'Gangapur', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';
INSERT INTO talukas (name, district_id) SELECT 'Kannad', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';
INSERT INTO talukas (name, district_id) SELECT 'Khuldabad', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';
INSERT INTO talukas (name, district_id) SELECT 'Paithan', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';
INSERT INTO talukas (name, district_id) SELECT 'Phulambri', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';
INSERT INTO talukas (name, district_id) SELECT 'Sillod', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';
INSERT INTO talukas (name, district_id) SELECT 'Soegaon', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';
INSERT INTO talukas (name, district_id) SELECT 'Vaijapur', id FROM districts WHERE name = 'Chhatrapati Sambhajinagar';

-- Dharashiv (8)
INSERT INTO talukas (name, district_id) SELECT 'Bhum', id FROM districts WHERE name = 'Dharashiv';
INSERT INTO talukas (name, district_id) SELECT 'Dharashiv', id FROM districts WHERE name = 'Dharashiv';
INSERT INTO talukas (name, district_id) SELECT 'Kalamb', id FROM districts WHERE name = 'Dharashiv';
INSERT INTO talukas (name, district_id) SELECT 'Lohara', id FROM districts WHERE name = 'Dharashiv';
INSERT INTO talukas (name, district_id) SELECT 'Omarga', id FROM districts WHERE name = 'Dharashiv';
INSERT INTO talukas (name, district_id) SELECT 'Paranda', id FROM districts WHERE name = 'Dharashiv';
INSERT INTO talukas (name, district_id) SELECT 'Tuljapur', id FROM districts WHERE name = 'Dharashiv';
INSERT INTO talukas (name, district_id) SELECT 'Washi', id FROM districts WHERE name = 'Dharashiv';

-- Dhule (4)
INSERT INTO talukas (name, district_id) SELECT 'Dhule', id FROM districts WHERE name = 'Dhule';
INSERT INTO talukas (name, district_id) SELECT 'Sakri', id FROM districts WHERE name = 'Dhule';
INSERT INTO talukas (name, district_id) SELECT 'Shirpur', id FROM districts WHERE name = 'Dhule';
INSERT INTO talukas (name, district_id) SELECT 'Sindkhede', id FROM districts WHERE name = 'Dhule';

-- Gadchiroli (12)
INSERT INTO talukas (name, district_id) SELECT 'Aheri', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Armori', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Bhamragad', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Chamorshi', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Desaiganj (Vadasa)', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Dhanora', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Etapalli', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Gadchiroli', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Korchi', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Kurkheda', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Mulchera', id FROM districts WHERE name = 'Gadchiroli';
INSERT INTO talukas (name, district_id) SELECT 'Sironcha', id FROM districts WHERE name = 'Gadchiroli';

-- Gondia (8)
INSERT INTO talukas (name, district_id) SELECT 'Amgaon', id FROM districts WHERE name = 'Gondia';
INSERT INTO talukas (name, district_id) SELECT 'Arjuni Morgaon', id FROM districts WHERE name = 'Gondia';
INSERT INTO talukas (name, district_id) SELECT 'Deori', id FROM districts WHERE name = 'Gondia';
INSERT INTO talukas (name, district_id) SELECT 'Gondiya', id FROM districts WHERE name = 'Gondia';
INSERT INTO talukas (name, district_id) SELECT 'Goregaon', id FROM districts WHERE name = 'Gondia';
INSERT INTO talukas (name, district_id) SELECT 'Sadak-Arjuni', id FROM districts WHERE name = 'Gondia';
INSERT INTO talukas (name, district_id) SELECT 'Salekasa', id FROM districts WHERE name = 'Gondia';
INSERT INTO talukas (name, district_id) SELECT 'Tirora', id FROM districts WHERE name = 'Gondia';

-- Hingoli (5)
INSERT INTO talukas (name, district_id) SELECT 'Aundha (Nagnath)', id FROM districts WHERE name = 'Hingoli';
INSERT INTO talukas (name, district_id) SELECT 'Hingoli', id FROM districts WHERE name = 'Hingoli';
INSERT INTO talukas (name, district_id) SELECT 'Kalamnuri', id FROM districts WHERE name = 'Hingoli';
INSERT INTO talukas (name, district_id) SELECT 'Sengaon', id FROM districts WHERE name = 'Hingoli';
INSERT INTO talukas (name, district_id) SELECT 'Vasmath', id FROM districts WHERE name = 'Hingoli';

-- Jalgaon (15)
INSERT INTO talukas (name, district_id) SELECT 'Amalner', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Bhadgaon', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Bhusawal', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Bodvad', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Chalisgaon', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Chopda', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Dharangaon', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Erandol', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Jalgaon', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Jamner', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Muktainagar (Edlabad)', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Pachora', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Parola', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Raver', id FROM districts WHERE name = 'Jalgaon';
INSERT INTO talukas (name, district_id) SELECT 'Yawal', id FROM districts WHERE name = 'Jalgaon';

-- Jalna (8)
INSERT INTO talukas (name, district_id) SELECT 'Ambad', id FROM districts WHERE name = 'Jalna';
INSERT INTO talukas (name, district_id) SELECT 'Badnapur', id FROM districts WHERE name = 'Jalna';
INSERT INTO talukas (name, district_id) SELECT 'Bhokardan', id FROM districts WHERE name = 'Jalna';
INSERT INTO talukas (name, district_id) SELECT 'Ghansawangi', id FROM districts WHERE name = 'Jalna';
INSERT INTO talukas (name, district_id) SELECT 'Jafrabad', id FROM districts WHERE name = 'Jalna';
INSERT INTO talukas (name, district_id) SELECT 'Jalna', id FROM districts WHERE name = 'Jalna';
INSERT INTO talukas (name, district_id) SELECT 'Mantha', id FROM districts WHERE name = 'Jalna';
INSERT INTO talukas (name, district_id) SELECT 'Partur', id FROM districts WHERE name = 'Jalna';

-- Kolhapur (12)
INSERT INTO talukas (name, district_id) SELECT 'Ajra', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Bhudargad', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Chandgad', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Gadhinglaj', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Gaganbawada', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Hatkanangle', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Kagal', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Karvir', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Panhala', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Radhanagari', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Shahuwadi', id FROM districts WHERE name = 'Kolhapur';
INSERT INTO talukas (name, district_id) SELECT 'Shirol', id FROM districts WHERE name = 'Kolhapur';

-- Latur (10)
INSERT INTO talukas (name, district_id) SELECT 'Ahmadpur', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Ausa', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Chakur', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Deoni', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Jalkot', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Latur', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Nilanga', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Renapur', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Shirur Anantpal', id FROM districts WHERE name = 'Latur';
INSERT INTO talukas (name, district_id) SELECT 'Udgir', id FROM districts WHERE name = 'Latur';

-- Mumbai: no talukas in the official data

-- Mumbai Suburban (3)
INSERT INTO talukas (name, district_id) SELECT 'Andheri', id FROM districts WHERE name = 'Mumbai Suburban';
INSERT INTO talukas (name, district_id) SELECT 'Borivali', id FROM districts WHERE name = 'Mumbai Suburban';
INSERT INTO talukas (name, district_id) SELECT 'Kurla', id FROM districts WHERE name = 'Mumbai Suburban';

-- Nagpur (14)
INSERT INTO talukas (name, district_id) SELECT 'Bhiwapur', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Hingna', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Kalameshwar', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Kamptee', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Katol', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Kuhi', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Mauda', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Nagpur (Rural)', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Nagpur (Urban)', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Narkhed', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Parseoni', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Ramtek', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Savner', id FROM districts WHERE name = 'Nagpur';
INSERT INTO talukas (name, district_id) SELECT 'Umred', id FROM districts WHERE name = 'Nagpur';

-- Nanded (16)
INSERT INTO talukas (name, district_id) SELECT 'Ardhapur', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Bhokar', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Biloli', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Deglur', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Dharmabad', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Hadgaon', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Himayatnagar', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Kandhar', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Kinwat', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Loha', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Mahur', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Mudkhed', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Mukhed', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Naigaon (Khairgaon)', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Nanded', id FROM districts WHERE name = 'Nanded';
INSERT INTO talukas (name, district_id) SELECT 'Umri', id FROM districts WHERE name = 'Nanded';

-- Nandurbar (6)
INSERT INTO talukas (name, district_id) SELECT 'Akkalkuwa', id FROM districts WHERE name = 'Nandurbar';
INSERT INTO talukas (name, district_id) SELECT 'Akrani', id FROM districts WHERE name = 'Nandurbar';
INSERT INTO talukas (name, district_id) SELECT 'Nandurbar', id FROM districts WHERE name = 'Nandurbar';
INSERT INTO talukas (name, district_id) SELECT 'Nawapur', id FROM districts WHERE name = 'Nandurbar';
INSERT INTO talukas (name, district_id) SELECT 'Shahade', id FROM districts WHERE name = 'Nandurbar';
INSERT INTO talukas (name, district_id) SELECT 'Talode', id FROM districts WHERE name = 'Nandurbar';

-- Nashik (15)
INSERT INTO talukas (name, district_id) SELECT 'Baglan', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Chandvad', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Deola', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Dindori', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Igatpuri', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Kalwan', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Malegaon', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Nandgaon', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Nashik', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Niphad', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Peth', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Sinnar', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Surgana', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Trimbakeshwar', id FROM districts WHERE name = 'Nashik';
INSERT INTO talukas (name, district_id) SELECT 'Yevla', id FROM districts WHERE name = 'Nashik';

-- Palghar (8)
INSERT INTO talukas (name, district_id) SELECT 'Dahanu', id FROM districts WHERE name = 'Palghar';
INSERT INTO talukas (name, district_id) SELECT 'Jawhar', id FROM districts WHERE name = 'Palghar';
INSERT INTO talukas (name, district_id) SELECT 'Mokhada', id FROM districts WHERE name = 'Palghar';
INSERT INTO talukas (name, district_id) SELECT 'Palghar', id FROM districts WHERE name = 'Palghar';
INSERT INTO talukas (name, district_id) SELECT 'Talasari', id FROM districts WHERE name = 'Palghar';
INSERT INTO talukas (name, district_id) SELECT 'Vasai', id FROM districts WHERE name = 'Palghar';
INSERT INTO talukas (name, district_id) SELECT 'Vikramgad', id FROM districts WHERE name = 'Palghar';
INSERT INTO talukas (name, district_id) SELECT 'Wada', id FROM districts WHERE name = 'Palghar';

-- Parbhani (9)
INSERT INTO talukas (name, district_id) SELECT 'Gangakhed', id FROM districts WHERE name = 'Parbhani';
INSERT INTO talukas (name, district_id) SELECT 'Jintur', id FROM districts WHERE name = 'Parbhani';
INSERT INTO talukas (name, district_id) SELECT 'Manwath', id FROM districts WHERE name = 'Parbhani';
INSERT INTO talukas (name, district_id) SELECT 'Palam', id FROM districts WHERE name = 'Parbhani';
INSERT INTO talukas (name, district_id) SELECT 'Parbhani', id FROM districts WHERE name = 'Parbhani';
INSERT INTO talukas (name, district_id) SELECT 'Pathri', id FROM districts WHERE name = 'Parbhani';
INSERT INTO talukas (name, district_id) SELECT 'Purna', id FROM districts WHERE name = 'Parbhani';
INSERT INTO talukas (name, district_id) SELECT 'Selu', id FROM districts WHERE name = 'Parbhani';
INSERT INTO talukas (name, district_id) SELECT 'Sonpeth', id FROM districts WHERE name = 'Parbhani';

-- Pune (16)
INSERT INTO talukas (name, district_id) SELECT 'Ambegaon', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Baramati', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Bhor', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Daund', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Haveli', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Indapur', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Junnar', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Khed', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Loni Kalbhor', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Mawal', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Mulshi', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Pimpri Chinchwad', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Pune City', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Purandhar', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Rajgad (Velhe)', id FROM districts WHERE name = 'Pune';
INSERT INTO talukas (name, district_id) SELECT 'Shirur', id FROM districts WHERE name = 'Pune';

-- Raigad (15)
INSERT INTO talukas (name, district_id) SELECT 'Alibag', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Karjat', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Khalapur', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Mahad', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Mangaon', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Mhasla', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Murud', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Panvel', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Pen', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Poladpur', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Roha', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Shrivardhan', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Sudhagad', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Tala', id FROM districts WHERE name = 'Raigad';
INSERT INTO talukas (name, district_id) SELECT 'Uran', id FROM districts WHERE name = 'Raigad';

-- Ratnagiri (9)
INSERT INTO talukas (name, district_id) SELECT 'Chiplun', id FROM districts WHERE name = 'Ratnagiri';
INSERT INTO talukas (name, district_id) SELECT 'Dapoli', id FROM districts WHERE name = 'Ratnagiri';
INSERT INTO talukas (name, district_id) SELECT 'Guhagar', id FROM districts WHERE name = 'Ratnagiri';
INSERT INTO talukas (name, district_id) SELECT 'Khed', id FROM districts WHERE name = 'Ratnagiri';
INSERT INTO talukas (name, district_id) SELECT 'Lanja', id FROM districts WHERE name = 'Ratnagiri';
INSERT INTO talukas (name, district_id) SELECT 'Mandangad', id FROM districts WHERE name = 'Ratnagiri';
INSERT INTO talukas (name, district_id) SELECT 'Rajapur', id FROM districts WHERE name = 'Ratnagiri';
INSERT INTO talukas (name, district_id) SELECT 'Ratnagiri', id FROM districts WHERE name = 'Ratnagiri';
INSERT INTO talukas (name, district_id) SELECT 'Sangameshwar', id FROM districts WHERE name = 'Ratnagiri';

-- Sangli (10)
INSERT INTO talukas (name, district_id) SELECT 'Atpadi', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Jat', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Kadegaon', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Kavathemahankal', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Khanapur', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Miraj', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Palus', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Shirala', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Tasgaon', id FROM districts WHERE name = 'Sangli';
INSERT INTO talukas (name, district_id) SELECT 'Walwa', id FROM districts WHERE name = 'Sangli';

-- Satara (11)
INSERT INTO talukas (name, district_id) SELECT 'Jaoli', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Karad', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Khandala', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Khatav', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Koregaon', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Mahabaleshwar', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Man', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Patan', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Phaltan', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Satara', id FROM districts WHERE name = 'Satara';
INSERT INTO talukas (name, district_id) SELECT 'Wai', id FROM districts WHERE name = 'Satara';

-- Sindhudurg (8)
INSERT INTO talukas (name, district_id) SELECT 'Devgad', id FROM districts WHERE name = 'Sindhudurg';
INSERT INTO talukas (name, district_id) SELECT 'Dodamarg', id FROM districts WHERE name = 'Sindhudurg';
INSERT INTO talukas (name, district_id) SELECT 'Kankavli', id FROM districts WHERE name = 'Sindhudurg';
INSERT INTO talukas (name, district_id) SELECT 'Kudal', id FROM districts WHERE name = 'Sindhudurg';
INSERT INTO talukas (name, district_id) SELECT 'Malwan', id FROM districts WHERE name = 'Sindhudurg';
INSERT INTO talukas (name, district_id) SELECT 'Sawantwadi', id FROM districts WHERE name = 'Sindhudurg';
INSERT INTO talukas (name, district_id) SELECT 'Vaibhavvadi', id FROM districts WHERE name = 'Sindhudurg';
INSERT INTO talukas (name, district_id) SELECT 'Vengurla', id FROM districts WHERE name = 'Sindhudurg';

-- Solapur (11)
INSERT INTO talukas (name, district_id) SELECT 'Akkalkot', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Barshi', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Karmala', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Madha', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Malshiras', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Mangalvedhe', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Mohol', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Pandharpur', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Sangole', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Solapur North', id FROM districts WHERE name = 'Solapur';
INSERT INTO talukas (name, district_id) SELECT 'Solapur South', id FROM districts WHERE name = 'Solapur';

-- Thane (7)
INSERT INTO talukas (name, district_id) SELECT 'Ambarnath', id FROM districts WHERE name = 'Thane';
INSERT INTO talukas (name, district_id) SELECT 'Bhiwandi', id FROM districts WHERE name = 'Thane';
INSERT INTO talukas (name, district_id) SELECT 'Kalyan', id FROM districts WHERE name = 'Thane';
INSERT INTO talukas (name, district_id) SELECT 'Murbad', id FROM districts WHERE name = 'Thane';
INSERT INTO talukas (name, district_id) SELECT 'Shahapur', id FROM districts WHERE name = 'Thane';
INSERT INTO talukas (name, district_id) SELECT 'Thane', id FROM districts WHERE name = 'Thane';
INSERT INTO talukas (name, district_id) SELECT 'Ulhasnagar', id FROM districts WHERE name = 'Thane';

-- Wardha (8)
INSERT INTO talukas (name, district_id) SELECT 'Arvi', id FROM districts WHERE name = 'Wardha';
INSERT INTO talukas (name, district_id) SELECT 'Ashti', id FROM districts WHERE name = 'Wardha';
INSERT INTO talukas (name, district_id) SELECT 'Deoli', id FROM districts WHERE name = 'Wardha';
INSERT INTO talukas (name, district_id) SELECT 'Hinganghat', id FROM districts WHERE name = 'Wardha';
INSERT INTO talukas (name, district_id) SELECT 'Karanja', id FROM districts WHERE name = 'Wardha';
INSERT INTO talukas (name, district_id) SELECT 'Samudrapur', id FROM districts WHERE name = 'Wardha';
INSERT INTO talukas (name, district_id) SELECT 'Seloo', id FROM districts WHERE name = 'Wardha';
INSERT INTO talukas (name, district_id) SELECT 'Wardha', id FROM districts WHERE name = 'Wardha';

-- Washim (6)
INSERT INTO talukas (name, district_id) SELECT 'Karanja', id FROM districts WHERE name = 'Washim';
INSERT INTO talukas (name, district_id) SELECT 'Malegaon', id FROM districts WHERE name = 'Washim';
INSERT INTO talukas (name, district_id) SELECT 'Mangrulpir', id FROM districts WHERE name = 'Washim';
INSERT INTO talukas (name, district_id) SELECT 'Manora', id FROM districts WHERE name = 'Washim';
INSERT INTO talukas (name, district_id) SELECT 'Risod', id FROM districts WHERE name = 'Washim';
INSERT INTO talukas (name, district_id) SELECT 'Washim', id FROM districts WHERE name = 'Washim';

-- Yavatmal (16)
INSERT INTO talukas (name, district_id) SELECT 'Arni', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Babulgaon', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Darwha', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Digras', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Ghatanji', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Kalamb', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Kelapur', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Mahagaon', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Maregaon', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Ner', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Pusad', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Ralegaon', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Umarkhed', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Wani', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Yavatmal', id FROM districts WHERE name = 'Yavatmal';
INSERT INTO talukas (name, district_id) SELECT 'Zari-Jamani', id FROM districts WHERE name = 'Yavatmal';