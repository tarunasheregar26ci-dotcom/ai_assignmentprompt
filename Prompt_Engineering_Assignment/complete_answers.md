# Completed Assignment: Prompt Engineering (Questions 1–11)

**Source:** *Prompts-1* (the supplied 11-page assignment).  
**Approach:** Each answer follows the original question order. Sample AI responses below are model-generated illustrative outputs for comparison; they are not claimed to be transcripts from an external AI experiment.

---

## 1. Basic Prompt Writing – Electricity

### Prompt A: Vague
> Tell me about electricity.

**Illustrative response:** Electricity is a form of energy associated with electric charges. It is used in homes, industries, transport and communication. It can be produced in power stations and delivered through electrical networks.

### Prompt B: Clear and specific
> Explain how electricity is generated in power plants and distributed to homes, using simple language suitable for high school students. Organize the answer under the headings generation, transmission, distribution and safety.

**Illustrative response:**
1. **Generation:** A power station converts another energy source into electrical energy. In many thermal, nuclear and hydroelectric stations, a turbine turns a generator. Solar photovoltaic panels convert sunlight directly into electricity.
2. **Transmission:** Transformers increase the voltage so electricity can travel long distances with lower current and lower resistive losses.
3. **Distribution:** Substations reduce the voltage in stages. Distribution lines and local transformers deliver electricity at a suitable voltage to buildings.
4. **At home:** A service connection, meter and distribution board supply circuits. Fuses or circuit breakers and proper earthing help protect people and equipment.

**Comparison and conclusion:** The vague prompt invites a broad overview, so the response may omit the process or use an unsuitable level of detail. The specific prompt identifies the topic scope, audience and structure. It produces a more focused, understandable and useful answer. The second prompt is better for the stated learning goal.

---

## 2. Zero-Shot Prompting – Ohm’s Law

**Zero-shot prompt (no example or background):**
> Explain Ohm’s Law.

**Answer:** Ohm’s Law states that, for a conductor whose physical conditions (especially temperature) remain constant, the current through it is directly proportional to the potential difference across it. Its formula is:

\[
V = IR
\]

where:
- \(V\) = voltage, measured in volts (V);
- \(I\) = current, measured in amperes (A);
- \(R\) = resistance, measured in ohms (Ω).

Rearranging gives \(I=V/R\) and \(R=V/I\).

**Evaluation:** The prompt alone is sufficient to obtain the central definition and formula. However, it does not specify the learner’s level, request units, mention the constant-temperature condition, or ask for an example. The answer may therefore be too brief or technical for a beginner.

**Improved prompt (for comparison):**
> Explain Ohm’s Law in simple words. Give a real-life example using a household bulb circuit, state the formula and units, and explain what happens to current if resistance increases while voltage stays constant.

**Conclusion:** Zero-shot prompting can answer a direct factual question, but adding audience, context and output requirements improves accessibility and completeness.

---

## 3. One-Shot and Few-Shot Prompting – Resistance Calculation

### One-shot prompt
> Example: In a circuit with voltage 10 V and current 2 A, resistance = V/I = 10/2 = 5 Ω.  
> Now calculate the resistance if voltage is 12 V and current is 3 A. Show the formula and substitution.

**Solution:**
\[
R=\frac{V}{I}=\frac{12}{3}=\boxed{4\ \Omega}
\]

### Few-shot prompt
> Example 1: V = 10 V, I = 2 A → R = 10/2 = 5 Ω.  
> Example 2: V = 15 V, I = 3 A → R = 15/3 = 5 Ω.  
> Example 3: V = 20 V, I = 4 A → R = 20/4 = 5 Ω.  
> Now calculate resistance when V = 18 V and I = 6 A. Follow the same format.

**Solution:**
\[
R=\frac{V}{I}=\frac{18}{6}=\boxed{3\ \Omega}
\]

**Observation:** One example demonstrates the expected method and formatting. Three examples reinforce the pattern and may make the output more consistent. However, examples do not guarantee correctness: the calculation and units must still be checked. The two new answers are 4 Ω and 3 Ω respectively.

---

## 4. Step-by-Step Reasoning Prompt – Current in Series Circuits

The requested structured method is shown as checkable calculation steps rather than private internal reasoning.

### Prompt and first solution
> Use Ohm’s Law to find current in a series circuit. Output: (1) known values, (2) equivalent resistance, (3) calculate current, (4) final answer with units to two decimal places. Data: V = 24 V; R1 = 3 Ω, R2 = 5 Ω, R3 = 4 Ω.

1. **Known values:** \(V=24\text{ V}\), \(R_1=3\ \Omega\), \(R_2=5\ \Omega\), \(R_3=4\ \Omega\).
2. **Equivalent resistance:** In series, resistances add: \(R_{eq}=3+5+4=12\ \Omega\).
3. **Current:** \(I=V/R_{eq}=24/12=2\text{ A}\).
4. **Final answer:** \(\boxed{I=2.00\text{ A}}\).

### Final question using the same format
> Now solve: V = 18 V; R1 = 2 Ω, R2 = 2 Ω, R3 = 1 Ω, R4 = 3 Ω.

1. **Known values:** \(V=18\text{ V}\); resistors are 2 Ω, 2 Ω, 1 Ω and 3 Ω.
2. **Equivalent resistance:** \(R_{eq}=2+2+1+3=8\ \Omega\).
3. **Current:** \(I=V/R_{eq}=18/8=2.25\text{ A}\).
4. **Final answer:** \(\boxed{I=2.25\text{ A}}\).

**Analysis:** Breaking the task into explicit steps reduces the chance of skipping the series-resistance sum or mixing up the formula. It also makes the result easy to audit. The method is especially useful for numerical problems, although the final arithmetic and units should always be independently checked.

---

## 5. Prompt Refinement – Water Cycle; Role-Based Prompting – Newton’s Laws

### A. Water-cycle prompt refinement

**Prompt 1 – Ambiguous**
> Tell me about the water cycle.

**Illustrative response:** The water cycle is the continuous movement of water between Earth’s surface and the atmosphere. It includes evaporation, condensation and precipitation.

**Limitation noticed:** The answer is correct but gives little detail about the stages and may not match a particular student’s level.

**Prompt 2 – Refined**
> Explain the water cycle briefly and describe its main stages in the correct sequence.

**Illustrative response:** Sunlight heats water in oceans, lakes and rivers, causing evaporation. Water vapour rises and cools, forming tiny droplets through condensation. The droplets form clouds. When they become heavy enough, water falls as precipitation such as rain, snow or hail. Water collects in rivers, lakes and oceans, and the cycle continues.

**Improvement:** The stages and their sequence are now explicit.

**Prompt 3 – More refined**
> Explain the water cycle in 4–5 short bullet points for Grade 8 students, using simple words. Include evaporation, condensation, precipitation and collection, and explain that the Sun drives the cycle.

**Illustrative response:**
- The Sun heats water in oceans, lakes and rivers. Some water changes into water vapour and rises; this is **evaporation**.
- The vapour cools in the atmosphere and changes into tiny water droplets; this is **condensation**.
- Droplets gather to form clouds.
- Water falls from clouds as rain, snow or hail; this is **precipitation**.
- Water gathers in rivers, lakes, oceans and the ground. The Sun heats it again, so the cycle repeats.

**Observation:** Each refinement adds a clearer scope, sequence, audience and output format. The third prompt is best for the specified Grade 8 task.

### B. Role-based prompting – Newton’s Laws of Motion

**(a) Expert engineer prompt**
> You are a mechanical engineering expert. Explain Newton’s three laws of motion with accurate technical language and practical engineering applications. Include equations where relevant.

**Illustrative response:**
1. **First law (inertia):** A body remains at rest or in uniform straight-line motion unless acted on by a non-zero resultant external force. Engineering example: vehicle restraints help manage an occupant’s tendency to continue moving when a vehicle decelerates.
2. **Second law:** The resultant force equals the rate of change of momentum; for constant mass, \(\sum F=ma\). Engineers use this relation to calculate acceleration, loads and required actuator forces.
3. **Third law:** When body A exerts a force on body B, body B exerts an equal-magnitude, opposite-direction force on A. Examples include rocket propulsion and the interaction forces between a tyre and the road.

**(b) High-school teacher prompt**
> You are a high-school physics teacher. Explain Newton’s three laws in simple language and give one everyday example for each.

**Illustrative response:**
1. **First law:** Things do not change their motion unless a force acts on them. A book stays on a table until someone pushes it.
2. **Second law:** A bigger force produces greater acceleration for the same mass. An empty trolley is easier to accelerate than a loaded trolley. Formula: \(F=ma\).
3. **Third law:** Every action force has an equal and opposite reaction force. When you jump, your feet push the ground down and the ground pushes you up.

**(c) Beginner prompt**
> Explain Newton’s three laws as if you are a beginner who has just learned them. Use very simple words and short examples.

**Illustrative response:**
- First law: An object keeps doing what it is doing unless a force changes it.
- Second law: Pushing harder makes an object speed up more; heavier objects need more force for the same acceleration.
- Third law: Forces come in pairs and act on different objects. When I push a wall, the wall pushes back on me.

**Comparison:** The engineer version is technical and application-focused; the teacher version is structured and balanced for learning; the beginner version uses short, informal explanations and less technical detail. For a classroom lesson, the high-school teacher prompt is the best match. The role instruction changes style and depth, not the underlying scientific laws.

---

## 6. Creative Engineering Problem – Low-Cost Rural Water Purification

**Prompt:**
> Brainstorm at least three practical ideas for a low-cost water purification system suitable for rural communities. Consider limited resources, locally available materials, ease of repair, sustainability, operating cost and safe operation. For each idea, explain how it works, its advantages, limitations and maintenance needs. Distinguish removal of particles from disinfection of disease-causing microorganisms, and do not claim that untreated water is safe to drink.

### Proposed ideas

**Idea 1 – Cloth pre-filtration followed by boiling**
- **How it works:** Allow muddy water to settle, filter it through a clean cloth to remove larger suspended particles, and then bring the clarified water to a rolling boil.
- **Advantages:** Simple, low initial cost, materials are widely available, and boiling is an established disinfection method when performed correctly.
- **Limitations:** Cloth filtration does not remove dissolved chemicals and is not a disinfection method. Boiling requires fuel and safe storage afterward.
- **Maintenance:** Wash and dry the cloth; store treated water in a clean, covered container.

**Idea 2 – Biosand/slow-sand filter followed by verified disinfection**
- **How it works:** Water passes slowly through graded sand and gravel. The filter reduces turbidity and some microorganisms. Use a locally approved disinfection step after filtration where microbial safety is required.
- **Advantages:** Can use locally sourced media, has low recurring chemical requirements, and can serve a household or community depending on design.
- **Limitations:** Requires correct construction, maturation and maintenance. It does not reliably remove all viruses, dissolved salts, pesticides or industrial chemicals. It must not be treated as a complete solution without validation.
- **Maintenance:** Follow a design-specific cleaning procedure; avoid disturbing the biological layer unnecessarily; monitor flow and water quality.

**Idea 3 – Solar disinfection (SODIS) for suitable small volumes**
- **How it works:** Relatively clear water is placed in suitable transparent bottles and exposed to strong sunlight for the validated exposure period specified by public-health guidance.
- **Advantages:** Low equipment cost and uses solar energy.
- **Limitations:** Weather, water turbidity, bottle condition and batch size affect suitability. It does not remove chemical contaminants and is not appropriate for every source or situation.
- **Maintenance:** Clean and replace scratched or damaged bottles; follow current public-health instructions exactly.

### Recommendation and safety
A practical community system may combine settling/pre-filtration, an appropriate validated filter, and a reliable disinfection method selected after testing the source water. First test for microbial contamination, turbidity, salinity and locally relevant chemical contaminants. Choose the process based on those results and have the finished water tested against applicable drinking-water standards. No single low-cost filter should be assumed to remove every hazard.

**Why this prompt is effective:** It gives a setting, cost/resource constraints, sustainability criteria and a consistent comparison format. Requiring limitations and water-safety distinctions discourages overconfident or unsafe recommendations.

---

## 7. Ethical Prompt Design – Inclusive Job Description

**Biased prompt:**
> Write a job description for a salesman who is energetic and young.

**Problems:**
- “Salesman” uses gender-specific language and may imply that the role is intended for men.
- “Young” introduces an age preference unrelated to the actual ability to perform the job.
- The prompt focuses on personal characteristics rather than relevant skills and responsibilities.

**Neutral and inclusive prompt:**
> Write an inclusive job description for a Sales Representative. Describe the role’s responsibilities, required skills, experience (if genuinely necessary), working conditions and performance expectations. Use gender-neutral language and do not express preferences based on age, gender, disability, religion or other irrelevant personal characteristics. Focus on job-related qualifications and provide equal-opportunity wording.

**Why the revision is more ethical:** It evaluates applicants on relevant competencies rather than stereotypes. It broadens fair access, avoids unnecessary exclusion and helps the employer communicate the real requirements of the position.

**Sample inclusive description:**

**Position:** Sales Representative

**Responsibilities:** Understand customer needs, explain products or services accurately, prepare quotations, maintain customer records, follow up on enquiries and work toward agreed sales targets.

**Skills:** Clear communication, active listening, problem-solving, product-learning ability, ethical conduct and teamwork. Relevant sales experience may be helpful but should not be required unless the role genuinely needs it.

**Equal opportunity:** Applications are welcomed from qualified candidates. Selection is based on role-related skills, qualifications and ability to perform the essential duties, with reasonable accommodation where applicable.

---

## 8. Simulated Customer Support Chatbot – Electronic Circuit Failure

**Prompt:**
> Act as a friendly, professional technical-support agent helping a customer whose electronic circuit is not working. Ask one diagnostic question at a time. Begin with safety: tell the customer to disconnect power before touching or changing wiring, and never ask them to work on exposed mains voltage or a charged high-voltage circuit. Ask about the circuit’s purpose, supply rating, symptoms, recent changes, wiring, polarity and visible component damage. Guide the customer through safe, low-voltage checks using a multimeter only if they know how to use it. Explain each step simply, wait for the customer’s result before proceeding, and recommend a qualified technician if mains voltage, overheating, smoke, damaged batteries or uncertainty is involved. Do not guess a component has failed without evidence.

### Example simulated conversation

**Agent:** Hello! I’ll help you troubleshoot this carefully. First, please disconnect the power supply. Is this a low-voltage battery-powered circuit, or is it connected to household mains electricity?

**Customer:** It is a 9 V battery circuit with an LED.

**Agent:** Thank you. With the battery disconnected, please check whether the LED is connected with the correct polarity. The longer LED lead is usually the anode (+), and the shorter lead is usually the cathode (−). Is there a current-limiting resistor in series with the LED?

**Customer:** Yes, there is a 330 Ω resistor.

**Agent:** Good. Please check that the resistor, LED and battery form one complete series path, with no loose jumper wires. Do not reconnect power until the wiring check is complete. Are any wires loose or components visibly damaged?

**Customer:** One wire was loose. I fixed it.

**Agent:** Great. Keep the supply disconnected while you confirm that the connections are secure and the LED polarity is correct. If everything looks correct, reconnect the 9 V battery. Does the LED light now? If it does not, tell me whether it is completely off or very dim, and we can choose the next safe check.

**Why this prompt works:** It defines the support role, tone, diagnostic sequence, one-question-at-a-time behavior and safety boundaries. It gathers evidence before suggesting repairs and avoids unsafe troubleshooting.

---

## 9. Multi-Language Prompting – Engineering Glossary in Kannada

**Step 1 – Translation-only prompt:**
> Translate these five engineering terms from English into Kannada: Voltage, Current, Resistance, Power and Circuit. Give only the Kannada equivalents in a numbered list.

**Translation:**
1. Voltage – ವೋಲ್ಟೇಜ್ (ವಿದ್ಯುತ್ ವಿಭವ ವ್ಯತ್ಯಾಸ)
2. Current – ವಿದ್ಯುತ್ ಪ್ರವಾಹ
3. Resistance – ವಿದ್ಯುತ್ ಪ್ರತಿರೋಧ
4. Power – ವಿದ್ಯುತ್ ಶಕ್ತಿ
5. Circuit – ವಿದ್ಯುತ್ ವಲಯ

**Step 2 – Translation with explanations prompt:**
> Translate the following five engineering terms into Kannada and give one simple, scientifically accurate sentence in Kannada explaining each term: Voltage, Current, Resistance, Power and Circuit.

**Kannada glossary with explanations:**

1. **ವೋಲ್ಟೇಜ್ (Voltage):** ಎರಡು ಬಿಂದುಗಳ ನಡುವಿನ ವಿದ್ಯುತ್ ವಿಭವ ವ್ಯತ್ಯಾಸವನ್ನು ವೋಲ್ಟೇಜ್ ಎನ್ನುತ್ತಾರೆ. ಇದನ್ನು ವೋಲ್ಟ್ (V) ನಲ್ಲಿ ಅಳೆಯಲಾಗುತ್ತದೆ.
2. **ವಿದ್ಯುತ್ ಪ್ರವಾಹ (Current):** ವಿದ್ಯುತ್ ಆವೇಶವು ಒಂದು ವಾಹಕದ ಮೂಲಕ ಹರಿಯುವ ದರವನ್ನು ವಿದ್ಯುತ್ ಪ್ರವಾಹ ಎನ್ನುತ್ತಾರೆ. ಇದನ್ನು ಆಂಪಿಯರ್ (A) ನಲ್ಲಿ ಅಳೆಯಲಾಗುತ್ತದೆ.
3. **ವಿದ್ಯುತ್ ಪ್ರತಿರೋಧ (Resistance):** ವಿದ್ಯುತ್ ಪ್ರವಾಹದ ಹರಿವಿಗೆ ವಸ್ತು ಒಡ್ಡುವ ವಿರೋಧವನ್ನು ಪ್ರತಿರೋಧ ಎನ್ನುತ್ತಾರೆ. ಇದನ್ನು ಓಮ್ (Ω) ನಲ್ಲಿ ಅಳೆಯಲಾಗುತ್ತದೆ.
4. **ವಿದ್ಯುತ್ ಶಕ್ತಿ (Power):** ವಿದ್ಯುತ್ ಶಕ್ತಿಯ ಬಳಕೆ ಅಥವಾ ವರ್ಗಾವಣೆಯ ದರವನ್ನು ವಿದ್ಯುತ್ ಶಕ್ತಿ ಎನ್ನುತ್ತಾರೆ. ಇದನ್ನು ವಾಟ್ (W) ನಲ್ಲಿ ಅಳೆಯಲಾಗುತ್ತದೆ.
5. **ವಿದ್ಯುತ್ ವಲಯ (Circuit):** ವಿದ್ಯುತ್ ಪ್ರವಾಹ ಹರಿಯಲು ಸಹಾಯ ಮಾಡುವ ಮುಚ್ಚಿದ ವಾಹಕ ಮಾರ್ಗವನ್ನು ವಿದ್ಯುತ್ ವಲಯ ಎನ್ನುತ್ತಾರೆ.

**Observation:** The first prompt gives short equivalents. The second adds definitions and measurement units, making the glossary more useful for learning. Technical terms can have regional variations; the English term in parentheses helps avoid ambiguity.

---

## 10. Prompt Gallery – Four Prompt Types and Their Effectiveness

The same sample inputs are used to compare the three templates for each task. The sample outputs are illustrative, not records of a separately conducted classroom experiment.

### A. Summarization

**Real-world task:** Summarize a lecture note on Ohm’s Law.

**Sample source text:** Ohm’s Law states that current is directly proportional to voltage when temperature and other physical conditions remain constant. The relation is V = IR. Voltage is measured in volts, current in amperes and resistance in ohms. A larger resistance produces less current if voltage remains constant.

**Template 1:** “Summarize the following lecture note in five bullet points.”

**Outcome:** A five-point list can capture definition, condition, formula, units and resistance-current relationship.

**Template 2:** “Write a 100-word summary highlighting only the key concepts.”

**Outcome:** A short paragraph is useful for revision but may use less scannable formatting.

**Template 3:** “Summarize this text as if explaining to a 10th-grade student.”

**Outcome:** The explanation uses simpler vocabulary and may be more accessible, but the length and structure are not controlled.

**Most effective:** Template 1 is best for quick revision because the requested bullet count gives a predictable, easy-to-scan structure. Template 3 is preferable when learner accessibility is the main priority.

### B. Information Extraction

**Real-world task:** Extract student names and roles from a project report.

**Sample source text:** “Ananya served as team leader. Ravi designed the circuit. Meera prepared the report. Imran tested the prototype.”

**Template 1:** “List only the names of students from this project report.”

**Outcome:** Ananya, Ravi, Meera and Imran. Roles are omitted.

**Template 2:** “Extract names and match them with their roles. Present the result in a table.”

**Outcome:**

| Student | Role |
|---|---|
| Ananya | Team leader |
| Ravi | Circuit designer |
| Meera | Report preparation |
| Imran | Prototype testing |

**Template 3:** “Identify key contributors and categorize them by responsibility.”

**Outcome:** Contributors are grouped by responsibility, but the model may paraphrase roles or omit the requested name-role pairing.

**Most effective:** Template 2 is best because the table explicitly preserves the relationship between each person and their role. The instruction should also say “use only information stated in the report” to prevent invented roles.

### C. Paraphrasing

**Real-world task:** Rewrite a technical paragraph for a short presentation.

**Sample source text:** “Renewable energy technologies convert naturally replenished resources, including sunlight, wind and flowing water, into usable energy. Their deployment can reduce dependence on fossil fuels, although output may vary with weather and location.”

**Template 1:** “Paraphrase the following paragraph in simpler language.”

**Outcome:** The paragraph becomes easier to understand, but its length may remain similar.

**Template 2:** “Rewrite this text in formal academic style.”

**Outcome:** The wording becomes more formal, which is useful for a report but not necessarily for speaking.

**Template 3:** “Rephrase this paragraph for a two-minute class presentation. Use short sentences and preserve the original meaning.”

**Outcome:** The response is audience-friendly and suitable for spoken delivery.

**Most effective:** Template 3 best matches the real-world purpose. It specifies audience, use and style while asking the model to preserve meaning.

### D. Question Answering

**Real-world task:** Prepare an exam answer to “State Ohm’s Law.”

**Template 1:** “Answer this question in one line.”

**Outcome:** “At constant temperature, current through a conductor is directly proportional to the voltage across it.” This is concise but omits the formula unless requested.

**Template 2:** “Give a detailed answer with an example.”

**Outcome:** Defines the law, gives \(V=IR\), explains the variables and may show a numerical example.

**Template 3:** “Answer as if you are a teacher explaining to students.”

**Outcome:** Gives a clear explanation, formula and a simple example, usually in a teaching tone.

**Most effective:** Template 3 is a good balance for learning and exam preparation. Template 1 is best only when a one-line response is explicitly required.

### Classroom flow
1. Divide students into groups; assign AI and evaluator roles.
2. Give every group the same source text or question.
3. Test all three templates for a task.
4. Compare accuracy, relevance, completeness, clarity and format.
5. Record which template best matches the task and explain why.

**Reflection:** Small changes such as audience, length, bullet count, table format and intended use can change response quality. Clear constraints improve consistency, but factual accuracy still needs verification against the source.

---

## 11. Engineering Challenge – Optimizing Solar Panel Placement on Campus Rooftops

**Challenge:** Optimize solar panel placement across four campus buildings with flat RCC and sloped metal roofs in Mangalore, India.

### Prompt v1 – Initial broad prompt
> Propose practical solutions for optimizing solar panel placement on our campus rooftops to maximize energy output and minimize cost.

**Likely response and gaps:** The AI may suggest south-facing panels, avoiding shade and comparing costs. However, the prompt does not give roof dimensions, orientation, shading, structural capacity, budget, electricity consumption or regulatory details. It cannot support a reliable system size or payback calculation.

### Prompt v2 – Add context and a structured method
> Our campus has four buildings with mixed roof types (flat RCC and sloped metal) in Mangalore, India. The indicative project budget is ₹25,00,000, and grid-tied, net-metered systems are intended, subject to applicable approvals. Prepare a step-by-step solar-placement feasibility plan. State assumptions and sources for solar resource data, module efficiency/power density and setbacks. Explain how usable roof area will be measured. Show how installed capacity and annual energy yield will be estimated. Compare two layout options with pros and cons. Identify cost components, payback inputs, risks and mitigations. Clearly separate measured site data from assumptions and do not invent roof dimensions or quotations.

**Improvement:** The location, building count, roof types, budget and intended connection arrangement are now defined. The response must describe a method and expose missing information rather than quietly inventing it.

### Prompt v3 – Add site constraints and required deliverables
> Using the same four-building campus in Mangalore and the ₹25,00,000 indicative budget, prepare a preliminary solar PV layout and feasibility report. The following site values must be supplied by the survey team before final design: roof structural load limit [kg/m²], roof dimensions and slope, obstacle/tree locations and shade profile, reserved roof area [m²], and required maintenance corridors [m]. Use actual electricity bills, tariff and applicable net-metering rules.  
> 
> Required deliverables:
> 1. A table for each building showing roof type, gross area, excluded area, usable area, proposed capacity (kWp), estimated annual generation (kWh), estimated cost and payback inputs.
> 2. Three alternatives: (A) maximum annual energy, (B) lowest initial cost, and (C) balanced energy and cost, each with pros and cons.
> 3. A clear list of assumptions, data sources, calculations and uncertainty ranges.
> 4. Structural, wind-load, waterproofing, fire-access, electrical-protection, earthing, lightning-protection and grid-interconnection checks.
> 5. High-level bill of materials and operations-and-maintenance plan.
> 6. Milestone timeline from survey and approvals through procurement, installation, inspection and commissioning.
> 7. Acceptance criteria based on approved design, safe commissioning, metering approval and measured system performance.
> 
> Do not fabricate missing measurements, vendor prices, regulatory approvals or a guaranteed payback. If a value is unavailable, mark it “to be measured/confirmed” and state how to obtain it.

**Why v3 is best:** It specifies the constraints and exact deliverables. It also prevents unsupported precision by requiring missing data to be identified. It enables comparable scenarios and a traceable decision.

### Preliminary solution and engineering method

**1. Survey and data collection**
- Measure each roof’s gross dimensions, slope, orientation and usable zones.
- Map parapets, lift rooms, water tanks, HVAC equipment, walkways, fire access and maintenance clearances.
- Conduct a shade survey for nearby buildings and trees across relevant times/seasons.
- Obtain a structural engineer’s assessment for dead load, wind uplift, anchoring and roof condition. Do not install until the structure is approved.
- Collect at least 12 months of electricity bills, sanctioned load, demand pattern, tariff and utility requirements.
- Confirm current Karnataka/India grid-connectivity, net-metering and electrical-safety requirements with the distribution utility and relevant authorities.

**2. Usable roof area**
For each building:
\[
A_{usable}=A_{gross}-A_{setbacks}-A_{obstacles}-A_{access}-A_{shade\ exclusions}
\]
This is a planning expression. The exclusions must be measured on the actual roof plan; they should not be guessed.

**3. Capacity estimate**
A preliminary module-count method is:
\[
N=\left\lfloor\frac{A_{usable}}{A_{module}\times f_{layout}}\right\rfloor
\]
\[
P_{DC}=N\times P_{module}
\]
where \(f_{layout}\) accounts for spacing, row geometry and access. A detailed layout must account for module dimensions, tilt, row-to-row shading, orientation, wind loads and manufacturer clearances.

**4. Annual energy estimate**
\[
E_{annual}\approx P_{DC}\times Y_{specific}
\]
where \(Y_{specific}\) is a site-appropriate specific yield in kWh/kWp/year obtained from a credible solar resource and system-loss assessment. Include shading, temperature, inverter, wiring, soiling, downtime and degradation assumptions. This estimate is not a measured generation figure.

**5. Compare three scenarios**
- **A – Maximum energy:** prioritize the highest safe usable capacity and energy yield, while respecting structural, shading, access and utility limits. Higher capital cost may result.
- **B – Lowest cost:** prioritize simpler roof zones and a smaller initial installation. This reduces initial expenditure but may leave some generation potential unused.
- **C – Balanced:** select roof zones with good solar exposure, manageable installation complexity and useful generation relative to cost. This is often the most practical option to evaluate first, but it cannot be selected conclusively without survey and bill data.

**6. Cost and payback**
Include modules, inverters, mounting structures, cabling, protection, earthing, monitoring, structural work, installation, approvals, taxes and contingency. Annual financial benefit should be calculated from self-consumed energy and exported energy under the actual applicable tariff/net-metering rules, minus operating and maintenance costs.

\[
\text{Simple payback (years)}=
\frac{\text{Net initial project cost}}{\text{Annual net financial savings}}
\]

The assignment’s ₹25,00,000 budget is a planning limit, not a vendor quotation. The stated target of payback within four years cannot be promised from the supplied information. It must be tested using verified capital cost, actual load profile, tariff, export compensation and realistic annual generation.

**7. Risks and mitigations**
- **Roof structural failure/wind uplift:** structural review and engineered mounting design before procurement.
- **Shading and lower output:** shade survey, string/inverter design and layout optimization.
- **Water leakage/corrosion:** roof-compatible mounting, approved waterproofing details and corrosion-resistant materials.
- **Electrical/fire hazards:** compliant DC/AC isolation, overcurrent protection, earthing, cable management, labeling and qualified installation.
- **Regulatory or net-metering delay:** obtain utility feasibility and approvals before committing to equipment.
- **Underperformance:** monitoring, commissioning tests, warranties and periodic cleaning/inspection.

**8. High-level timeline (indicative sequence, durations to be confirmed)**
1. Site survey, bill collection and structural assessment.
2. Solar resource/shading analysis and preliminary layouts.
3. Utility feasibility, regulatory review and approvals.
4. Detailed engineering, procurement and contractor selection.
5. Installation and electrical integration.
6. Inspection, testing, meter approval and commissioning.
7. Performance monitoring and scheduled maintenance.

**9. Acceptance criteria**
- Structural and electrical designs are reviewed and approved by qualified professionals.
- Utility and required statutory approvals are received.
- Installation passes documented electrical, earthing, protection and commissioning tests.
- Metering/export configuration is approved where applicable.
- Monitoring is operational and actual generation is compared with the approved design estimate over an agreed period.
- Safety access, labeling, documentation, warranties and O&M responsibilities are handed over.

### Final analysis
Prompt v1 is too broad to generate a dependable engineering plan. Prompt v2 adds location, building/roof context, budget and a structured feasibility method. Prompt v3 adds site-specific constraints, mandatory outputs and rules against invented data. The third prompt therefore produces the most complete and actionable report framework. A final engineering design and credible payback decision still require the missing site survey, structural assessment, electricity bills, utility rules and current quotations.

---

## Overall Conclusion

The exercises demonstrate that effective prompting depends on clearly stating the task, context, audience, constraints and expected output. Examples can teach a model a calculation pattern; structured steps make numerical answers easier to verify; role and audience instructions adjust explanation style; and explicit safety and fairness requirements improve responsible outputs. Prompt quality improves the usefulness and consistency of a response, but it does not replace checking calculations, technical claims, source evidence or real-world safety requirements.
