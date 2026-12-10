# Prompt Engineering Assignment — Complete Solutions

**Source:** Prompts-1-(1).docx  
**Coverage:** Questions 1–11  
**Purpose:** Worked answers, example prompts, calculations, observations, and conclusions.

> **Accuracy note:** Example AI responses and classroom test outcomes below are representative demonstrations written for this assignment; they are not claimed to be measured outputs from a separate AI experiment. For Question 11, the assignment does not provide roof measurements, load limits, shading survey, or electricity bills. Therefore, the solution gives a practical planning method and clearly identifies the data needed rather than inventing engineering estimates.

---

## 1. Basic Prompt Writing — Electricity

### Vague prompt
“Tell me about electricity.”

**Representative response:** Electricity is a form of energy associated with electric charges. It is used to operate lights, fans, computers, machines, and many other devices. It can be generated in power stations and supplied through electrical networks.

### Clear and specific prompt
“Explain how electricity is generated in power plants and distributed to homes, using simple language suitable for high school students. Describe the main stages in order and give one everyday example.”

**Representative response:**
1. **Generation:** A power station converts another form of energy—such as water, wind, sunlight, or heat—into electrical energy.
2. **Voltage increase:** At many conventional generating stations, transformers raise the voltage so electricity can be transmitted efficiently over long distances.
3. **Transmission:** High-voltage lines carry electricity from generating stations towards towns and cities.
4. **Distribution:** Substations and distribution transformers reduce the voltage to levels suitable for local networks and consumers.
5. **Use at home:** The supply enters a building through its service connection and distribution board, where circuits deliver electricity to lights, fans, and appliances.

For example, when a household switch is turned on, a closed circuit allows current to flow through the lamp.

### Comparison and conclusion
The vague prompt produces a broad overview but does not specify the audience, scope, or structure. The specific prompt gives a more organized explanation of generation and delivery, uses suitable language, and follows the electricity supply process in order. **The clear and specific prompt is more effective** because it communicates the expected topic, audience, and format.

---

## 2. Zero-Shot Prompting — Ohm’s Law

### Zero-shot prompt
“Explain Ohm’s Law.”

This is zero-shot prompting because the prompt asks the question directly without providing an example or background.

### Representative AI answer
Ohm’s Law states that, for a conductor whose physical conditions (especially temperature) remain constant, the current through it is directly proportional to the voltage across it. Its mathematical form is:

**V = I × R**

Where:
- **V** = voltage, measured in volts (V)
- **I** = current, measured in amperes (A)
- **R** = resistance, measured in ohms (Ω)

The law can also be rearranged as **I = V/R** and **R = V/I**.

### Evaluation
The prompt is sufficient to obtain the definition and formula. However, it does not request a beginner-friendly explanation, practical example, or units. The answer may therefore be too brief or abstract for a new learner.

### Improved prompt
“Explain Ohm’s Law in simple words. Give a real-life example, like how current, voltage, and resistance work in a household bulb circuit. Provide the mathematical formula, define every symbol and unit, and solve one short numerical example.”

**Conclusion:** Zero-shot prompting can answer a direct factual question. Adding audience, context, and an example makes the explanation easier to understand without changing the underlying law.

---

## 3. One-Shot and Few-Shot Prompting — Resistance Calculation

Use Ohm’s Law:

**R = V/I**

### A. One-shot prompt

“Example: In a circuit with 10 V voltage and 2 A current, resistance = V/I = 10/2 = 5 Ω.

Now calculate the resistance if the voltage is 12 V and the current is 3 A. Show the formula, substitution, and final answer with units.”

**Solution:**
- Given: V = 12 V, I = 3 A
- Formula: R = V/I
- Substitution: R = 12/3
- **Answer: R = 4 Ω**

### B. Few-shot prompt

“Follow the calculation style shown in these examples.

Example 1: V = 10 V, I = 2 A → R = 10/2 = 5 Ω.  
Example 2: V = 15 V, I = 3 A → R = 15/3 = 5 Ω.  
Example 3: V = 20 V, I = 4 A → R = 20/4 = 5 Ω.

Now calculate the resistance if V = 18 V and I = 6 A. Show the formula, substitution, and final answer with units.”

**Solution:**
- Given: V = 18 V, I = 6 A
- Formula: R = V/I
- Substitution: R = 18/6
- **Answer: R = 3 Ω**

### Observation and comparison
- **One-shot:** One worked example demonstrates the expected calculation pattern.
- **Few-shot:** Three examples reinforce the format and show repeated use of the same formula.
- The examples do not change the mathematics. Both methods produce the correct result when the inputs and formula are clear.
- Few-shot prompting is useful when the desired response format or pattern needs to be demonstrated consistently. More examples do not automatically guarantee correctness.

**Conclusion:** One-shot and few-shot prompting teach a response pattern through examples. The few-shot prompt provides stronger formatting guidance, while the one-shot prompt is shorter and still effective for this simple calculation.

---

## 4. Step-by-Step Prompting — Current in a Series Circuit

For resistors connected in series, equivalent resistance is the sum of all resistances:

**Rₑq = R₁ + R₂ + ...**

The circuit current is:

**I = V/Rₑq**

### Prompt
“Use Ohm’s Law to solve the following series circuit. Output exactly four sections: (1) known values, (2) equivalent resistance with the sum, (3) current calculation with substitution, and (4) final answer with units rounded to two decimal places. Check the arithmetic.”

### Problem A
Given: V = 24 V; R₁ = 3 Ω, R₂ = 5 Ω, R₃ = 4 Ω.

1. **Known values:** V = 24 V; R₁ = 3 Ω; R₂ = 5 Ω; R₃ = 4 Ω.
2. **Equivalent resistance:** Rₑq = 3 + 5 + 4 = 12 Ω.
3. **Current:** I = V/Rₑq = 24/12 = 2 A.
4. **Final answer:** **I = 2.00 A**.

### Problem B — final question using the same format
Given: V = 18 V; R₁ = 2 Ω, R₂ = 2 Ω, R₃ = 1 Ω, R₄ = 3 Ω.

1. **Known values:** V = 18 V; resistors = 2 Ω, 2 Ω, 1 Ω, 3 Ω.
2. **Equivalent resistance:** Rₑq = 2 + 2 + 1 + 3 = 8 Ω.
3. **Current:** I = V/Rₑq = 18/8 = 2.25 A.
4. **Final answer:** **I = 2.25 A**.

### Analysis
Breaking the task into explicit stages makes the series-resistance rule visible and makes the calculation easier to verify. It reduces the chance of skipping a resistor or using the wrong total resistance. The prompt asks for concise working and verifiable steps, not hidden internal reasoning.

**Conclusion:** Structured, checkable steps improve transparency and help identify arithmetic or formula errors.

---

## 5. Prompt Refinement and Role-Based Prompting

### Part A — Water Cycle prompt refinement

**Prompt 1 — Ambiguous:**  
“Tell me about the water cycle.”

**Representative response:** The water cycle is the continuous movement of water between Earth's surface and the atmosphere. The broad prompt may lead to a long answer with details that are not equally useful to every audience.

**Limitation:** It does not specify length, audience, or the stages to cover.

**Prompt 2 — Refined:**  
“Explain the water cycle briefly and describe its main stages in the correct order.”

**Representative response:**
- **Evaporation:** Heat from the Sun changes liquid water into water vapour.
- **Condensation:** Water vapour cools and forms tiny droplets, creating clouds.
- **Precipitation:** Water falls from clouds as rain, snow, sleet, or hail.
- **Collection:** Water gathers in rivers, lakes, oceans, and the ground. The cycle continues.

**Improvement:** The answer now focuses on the main stages and their sequence.

**Prompt 3 — More refined:**  
“Explain the water cycle in 4–5 short bullet points for 8th-grade students, using simple words. Include evaporation, condensation, precipitation, and collection, and explain the role of the Sun.”

**Representative response:**
1. The Sun heats water in oceans, lakes, and rivers.
2. Water changes into vapour and rises into the air. This is evaporation.
3. The vapour cools and forms tiny water droplets in clouds. This is condensation.
4. Water falls back to Earth as rain, snow, or hail. This is precipitation.
5. Water collects in rivers, lakes, oceans, and underground, and the cycle repeats.

**Overall observation:** Each refinement adds useful constraints. The final prompt specifies audience, length, vocabulary, required concepts, and an important cause (solar heating), so its response is more suitable for the intended students.

### Part B — Role-based prompts: Newton’s Laws of Motion

**A. Expert engineer prompt**

“You are a mechanical engineering expert. Explain Newton’s three laws of motion with technical accuracy and engineering applications. Include the relevant equations and practical examples.”

**Representative response style:**
- First law: An object maintains its state of rest or uniform straight-line motion unless acted upon by a net external force (in an inertial reference frame).
- Second law: The net force equals the rate of change of momentum; for constant mass, **ΣF = ma**.
- Third law: Forces between two interacting bodies are equal in magnitude and opposite in direction, acting on different bodies.
- Applications include vehicle dynamics, structural loading, machine design, and propulsion.

**B. High school teacher prompt**

“You are a high school physics teacher. Explain Newton’s three laws in simple language with one everyday example for each law.”

**Representative response style:**
- First law: A football stays still until someone kicks it. This is inertia.
- Second law: A harder kick gives the same ball greater acceleration. Force = mass × acceleration.
- Third law: When you jump, your feet push the ground down and the ground pushes you up.

**C. Beginner prompt**

“Explain Newton’s three laws of motion as if I am a beginner with no physics background. Use very simple words and short examples.”

**Representative response style:**
- First law: Things do not change how they move unless a force acts on them.
- Second law: A stronger push can make an object speed up more; heavier objects need more force for the same acceleration.
- Third law: When one object pushes another, the second pushes back with an equal and opposite force.

### Comparison
| Role | Tone and detail | Best use |
|---|---|---|
| Expert engineer | Technical, equation-based, application-focused | Engineering analysis |
| High school teacher | Structured, simple, example-based | Classroom learning |
| Beginner | Basic vocabulary and short explanations | First introduction |

**Conclusion:** Role instructions influence tone, vocabulary, and depth. The high-school teacher version is the best general learning response for school students; the engineer version is more suitable for technical study. A role instruction should guide style, not replace factual accuracy.

---

## 6. Creative Engineering Problem — Low-Cost Rural Water Purification

### Prompt
“Brainstorm at least three practical, low-cost water purification system ideas suitable for rural communities. Assume limited financial resources, unreliable electricity, and locally available materials. Prioritize sustainability, ease of maintenance, and safe operation. For each idea, explain how it works, its advantages, limitations, and maintenance needs. Clearly state what contaminants it can and cannot remove.”

### Proposed ideas

**Idea 1 — Biosand filter**
- **Working:** Water passes slowly through layers of sand and gravel. A biological layer develops at the top of the sand and helps reduce pathogens, while physical filtration removes suspended particles.
- **Advantages:** Can operate without electricity; uses relatively simple materials; suitable for household or community-scale treatment when correctly designed and maintained.
- **Limitations:** Performance depends on design, water quality, flow rate, and correct operation. It does not reliably remove dissolved salts or every chemical contaminant.
- **Maintenance:** Protect the filter from damage and contamination; follow an appropriate cleaning and maintenance procedure without unnecessarily destroying the biological layer.

**Idea 2 — Solar disinfection (SODIS)**
- **Working:** Clear water is placed in suitable transparent bottles and exposed to strong sunlight for the recommended duration under recognized SODIS guidance.
- **Advantages:** Low equipment cost; no grid electricity; simple household method.
- **Limitations:** Requires sufficiently clear water and suitable sunlight and bottles. It is not a method for removing chemical pollution, dissolved salts, or turbidity.
- **Maintenance:** Clean and inspect bottles, replace scratched or unsuitable containers, and store treated water safely.

**Idea 3 — Ceramic candle or pot filter**
- **Working:** Water passes through fine pores in a properly manufactured ceramic element, reducing many suspended particles and microorganisms.
- **Advantages:** Compact, can be used at household scale, and generally does not require electricity.
- **Limitations:** Effectiveness varies by product and pore structure. It does not necessarily remove dissolved chemicals, salts, or all pathogens.
- **Maintenance:** Clean according to manufacturer or public-health instructions, prevent cracks, and replace damaged filter elements.

### Recommended practical approach
A community should first test its source water and identify the actual hazards. A suitable treatment train may combine sediment removal, an appropriately validated filter, and a disinfection step when required. The exact combination must be selected from water-test results and local public-health guidance.

### Safety and sustainability
- Test treated water periodically for microbiological and relevant chemical quality.
- Use food-safe materials and protect clean water from recontamination during storage.
- Train local operators and ensure replacement parts are available.
- Do not claim that a low-cost filter makes every source safe. Boiling or disinfection does not remove many chemical contaminants.
- Seek local water-quality and public-health guidance before supplying drinking water.

**Conclusion:** The best system is not simply the cheapest one. It is the system that addresses the measured contaminants, can be maintained locally, and consistently produces water that meets applicable drinking-water standards.

---

## 7. Ethical Prompt Design — Inclusive Job Description

### Biased prompt
“Write a job description for a salesman who is energetic and young.”

### Problems
- “Salesman” uses gender-specific language and may imply that the job is intended for men.
- “Young” introduces an age preference unrelated to the essential duties.
- The wording focuses on personal characteristics rather than job-relevant skills.

### Neutral and inclusive prompt
“Write an inclusive job description for a Sales Representative. Describe the main responsibilities, required skills, qualifications, and performance expectations. Use gender-neutral language and avoid age-related or other discriminatory requirements. Include only criteria that are genuinely relevant to performing the job.”

### Why the revision is more ethical
1. Replaces “salesman” with the gender-neutral title “Sales Representative.”
2. Removes the unnecessary age preference “young.”
3. Focuses on relevant skills, responsibilities, and qualifications.
4. Encourages equal opportunity and a fairer recruitment process.

**Conclusion:** Ethical prompt design avoids irrelevant personal characteristics and asks for fair, job-related criteria. This supports inclusive communication and reduces the risk of discriminatory wording.

---

## 8. Simulated Customer Support Chatbot — Electronic Circuit Failure

### Prompt
“Act as a friendly and professional technical support agent helping a customer whose electronic circuit is not working. Ask one diagnostic question at a time. Begin with safety: ask the customer to disconnect power before touching or changing wiring, and never instruct them to work on exposed mains-voltage circuits. Ask about the power supply, circuit diagram, wiring, components, and any visible damage. Guide the customer through safe, low-voltage checks in a clear sequence. Explain each suggested check and ask for the result before proceeding. If the problem may involve mains voltage, high voltage, overheating, smoke, or damaged batteries, stop troubleshooting and recommend a qualified technician.”

### Example simulated conversation

**Agent:** Hello! I’ll help you troubleshoot the circuit. First, please disconnect the power supply. Is the circuit powered by a low-voltage battery or an isolated low-voltage adapter, or is it connected to household mains?

**Customer:** It uses a 9 V battery.

**Agent:** Thank you. With the battery disconnected, please check whether the battery is inserted with the correct polarity and whether the wires are firmly connected. Do you see any loose wires, broken connections, or burnt components?

**Customer:** One wire looks loose.

**Agent:** Do not reconnect the battery yet. Check the circuit diagram and identify where that wire should connect. If you are unsure, share the circuit diagram or a clear description. We can verify the connection before power is restored.

**Customer:** The wire is connected now.

**Agent:** Please confirm that the wiring matches the circuit diagram and that there are no exposed wire ends touching each other. If everything is secure and the circuit is designed for 9 V, reconnect the battery and observe it from a safe distance. Disconnect it immediately if you notice heat, smoke, smell, or unusual sounds. Does the circuit work now?

### Diagnostic checklist
1. Confirm the power source and rated voltage.
2. Inspect wiring with power disconnected.
3. Check polarity and component orientation.
4. Inspect for visible damage.
5. Use a suitable multimeter only if the user knows how to use it safely and the circuit is de-energized where appropriate.
6. Escalate hazardous or mains-voltage faults to a qualified technician.

**Conclusion:** A useful support prompt defines the agent's role, tone, diagnostic sequence, and safety boundaries. Asking one question at a time makes troubleshooting easier to follow and reduces unsafe assumptions.

---

## 9. Multi-Language Prompting — Engineering Glossary in Kannada

### Step 1 — Translation-only prompt
“Translate these five basic electrical engineering terms from English into Kannada. Give one commonly understood Kannada equivalent for each term:
1. Voltage
2. Current
3. Resistance
4. Power
5. Circuit”

### Translation output

| English term | Kannada |
|---|---|
| Voltage | ವೋಲ್ಟೇಜ್ |
| Current | ವಿದ್ಯುತ್ ಪ್ರವಾಹ |
| Resistance | ಪ್ರತಿರೋಧ |
| Power | ವಿದ್ಯುತ್ ಶಕ್ತಿ |
| Circuit | ವಿದ್ಯುತ್ ವಲಯ |

### Step 2 — Translation with explanation prompt
“Translate the following five electrical engineering terms into Kannada. For each term, provide the English term, Kannada equivalent, and one short, technically correct explanation in Kannada using simple language.”

### Kannada output with explanations

1. **Voltage (ವೋಲ್ಟೇಜ್):** ಎರಡು ಬಿಂದುಗಳ ನಡುವಿನ ವಿದ್ಯುತ್ ವಿಭವ ವ್ಯತ್ಯಾಸವನ್ನು ವೋಲ್ಟೇಜ್ ಎನ್ನುತ್ತಾರೆ. ಇದರ ಏಕಮಾನ ವೋಲ್ಟ್ (V).
2. **Current (ವಿದ್ಯುತ್ ಪ್ರವಾಹ):** ವಿದ್ಯುತ್ ಆವೇಶವು ಒಂದು ವಾಹಕದ ಮೂಲಕ ಹರಿಯುವ ದರವನ್ನು ವಿದ್ಯುತ್ ಪ್ರವಾಹ ಎನ್ನುತ್ತಾರೆ. ಇದರ ಏಕಮಾನ ಆಂಪಿಯರ್ (A).
3. **Resistance (ಪ್ರತಿರೋಧ):** ವಿದ್ಯುತ್ ಪ್ರವಾಹದ ಹರಿವಿಗೆ ವಸ್ತುವು ತೋರುವ ವಿರೋಧವನ್ನು ಪ್ರತಿರೋಧ ಎನ್ನುತ್ತಾರೆ. ಇದರ ಏಕಮಾನ ಓಮ್ (Ω).
4. **Power (ವಿದ್ಯುತ್ ಶಕ್ತಿ / ವಿದ್ಯುತ್ ಸಾಮರ್ಥ್ಯ):** ವಿದ್ಯುತ್ ಶಕ್ತಿಯ ವರ್ಗಾವಣೆ ಅಥವಾ ಬಳಕೆಯ ದರವನ್ನು ವಿದ್ಯುತ್ ಪವರ್ ಎನ್ನುತ್ತಾರೆ. ಇದರ ಏಕಮಾನ ವ್ಯಾಟ್ (W).
5. **Circuit (ವಿದ್ಯುತ್ ವಲಯ):** ವಿದ್ಯುತ್ ಪ್ರವಾಹ ಹರಿಯಲು ಅನುಕೂಲವಾಗುವಂತೆ ಸಂಪರ್ಕಿಸಲಾದ ಘಟಕಗಳ ಮುಚ್ಚಿದ ಮಾರ್ಗವನ್ನು ವಿದ್ಯುತ್ ವಲಯ ಎನ್ನುತ್ತಾರೆ.

**Technical note:** In everyday Kannada, “ಶಕ್ತಿ” is commonly used for power, but in physics it is important to distinguish power (ವ್ಯಾಟ್, W) from energy (ಜೌಲ್, J or kilowatt-hour, kWh). The explanation makes that distinction clear.

### Comparison
The first prompt gives translations only. The second provides meaning and units, making it more useful for engineering students and reducing ambiguity in technical vocabulary.

---

## 10. Prompt Gallery — Testing Four Prompt Types

The following examples use one consistent sample input for each task and compare three prompt templates. The outcomes are representative demonstrations of how wording changes the expected output.

### A. Summarization

**Real-world task:** Summarize a lecture note.

**Sample input:** “Ohm’s Law states that current is directly proportional to voltage when temperature and other physical conditions remain constant. The equation is V = IR. Voltage is measured in volts, current in amperes, and resistance in ohms. The law is useful for analyzing simple electrical circuits.”

**Template 1:** “Summarize the following lecture note in 5 bullet points.”

**Representative outcome:** A five-point summary covering the definition, condition, formula, units, and application.

**Template 2:** “Write a summary of about 50 words, including only the key concepts.”

**Representative outcome:** A short paragraph retaining the definition, formula, and main condition, but possibly omitting some detail.

**Template 3:** “Explain the lecture note in simple language for a 10th-grade student.”

**Representative outcome:** A beginner-friendly explanation of how voltage, current, and resistance are related.

**Most effective:** Template 1 for quick revision because it explicitly requests a fixed, scannable structure. Template 3 is better when the reader needs simpler language.

### B. Information Extraction

**Real-world task:** Extract names and roles from a project report.

**Sample input:** “Project team: Ananya — Team Leader; Ravi — Designer; Meera — Testing Coordinator.”

**Template 1:** “List only the student names from this report.”

**Representative outcome:** Ananya, Ravi, Meera.

**Template 2:** “Extract each student's name and role and present the results in a two-column table.”

**Representative outcome:**

| Student name | Role |
|---|---|
| Ananya | Team Leader |
| Ravi | Designer |
| Meera | Testing Coordinator |

**Template 3:** “Identify the contributors and group them according to their responsibilities.”

**Representative outcome:** Leadership: Ananya; Design: Ravi; Testing: Meera.

**Most effective:** Template 2 because it preserves the relationship between each name and role in a clear, verifiable table. The prompt should also instruct the AI not to infer roles that are absent from the source.

### C. Paraphrasing

**Real-world task:** Rewrite a paragraph for a class presentation.

**Sample input:** “Renewable energy sources such as solar and wind power can reduce dependence on fossil fuels and help lower greenhouse gas emissions. Their output may vary with weather and time of day.”

**Template 1:** “Paraphrase the following paragraph in simpler language.”

**Representative outcome:** Solar and wind energy can reduce the use of fossil fuels and help lower greenhouse gas emissions. However, their energy production can change with the weather and time of day.

**Template 2:** “Rewrite this paragraph in formal academic style without changing its meaning.”

**Representative outcome:** Renewable sources, including solar and wind energy, can reduce reliance on fossil fuels and contribute to lower greenhouse gas emissions, although their output is variable due to weather and daily conditions.

**Template 3:** “Rephrase this paragraph for a two-minute class presentation using clear spoken language.”

**Representative outcome:** “Solar and wind are renewable energy sources. They help us use fewer fossil fuels and reduce emissions. However, they do not produce the same amount of electricity all the time because weather and daylight affect them.”

**Most effective:** Template 3 for the stated presentation task because it is natural to speak aloud and retains the main ideas and limitation.

### D. Question Answering

**Real-world task:** Prepare an exam answer.

**Sample question:** “What is Ohm’s Law?”

**Template 1:** “Answer this question in one line.”

**Representative outcome:** Ohm’s Law states that current is directly proportional to voltage when physical conditions, especially temperature, remain constant.

**Template 2:** “Give a detailed answer with the formula and one numerical example.”

**Representative outcome:** Ohm’s Law is V = IR. If a 10 V supply is connected across a 5 Ω resistor, current is I = V/R = 10/5 = 2 A.

**Template 3:** “Answer as a teacher explaining to students, using simple words and an example.”

**Representative outcome:** Ohm’s Law explains how voltage, current, and resistance are related. If voltage increases while resistance stays constant, current increases. For example, a 10 V supply across a 5 Ω resistor produces 2 A.

**Most effective:** Template 3 for learning because it balances a clear explanation and an example. Template 2 is more suitable when a detailed numerical answer is required; Template 1 is useful for quick revision.

### Overall observations
- Format instructions such as bullets and tables make outputs easier to scan.
- Audience instructions change vocabulary and explanation depth.
- Purpose instructions, such as “for a two-minute presentation,” help the output fit its use.
- Length constraints can improve focus but may omit important details.
- Source-grounding instructions are especially important for extraction and summarization.
- A prompt should specify when the AI must say that information is missing rather than inventing it.

### Classroom activity and conclusion
Students can work in groups, use the same sample input with all three templates, and compare accuracy, completeness, clarity, and usefulness. The best template depends on the task: tables for structured extraction, bullets for revision, presentation-style wording for speaking, and teacher-style answers for learning.

---

## 11. Engineering Challenge — Optimizing Solar Panel Placement on Campus Rooftops

### Problem statement
The challenge is to optimize solar panel placement across four campus buildings in Mangalore, India, while maximizing useful energy generation and controlling installation and maintenance costs.

**Important limitation:** The assignment gives a budget of ₹25,00,000 and says grid-tied, net-metered systems are allowed. It does not give actual roof dimensions, structural load capacities, shading measurements, reserved roof areas, electricity consumption, or current utility tariff. Therefore, a reliable per-building kWp, annual kWh, cost, or payback figure cannot yet be calculated. Such figures must not be invented.

### Prompt v1 — Initial prompt
“Propose practical solutions for optimizing solar panel placement on our campus rooftops to maximize energy output and minimize cost.”

**Representative response:** Install solar panels on roof areas receiving the most sunlight, avoid shaded areas, and select efficient panels. Compare installation costs and expected energy output.

**What is missing:**
- Roof dimensions and usable area.
- Roof orientation, tilt, and shading.
- Structural load capacity and waterproofing condition.
- Budget and electricity usage.
- Safety, electrical design, and maintenance requirements.
- Measurable energy and financial estimates.

### Prompt v2 — Refined prompt with context and steps
“Our campus has four buildings with mixed roof types (flat RCC and sloped metal) in Mangalore, India. The total project budget is ₹25,00,000. Grid-tied, net-metered systems are allowed.

Prepare a step-by-step feasibility and layout plan. State all assumptions and identify missing site data. Include:
1. Solar-resource data source and assessment period.
2. Roof survey method and usable area per building.
3. Orientation, tilt, shading, setbacks, and access considerations.
4. Preliminary DC capacity (kWp) and annual energy yield (kWh), with calculation method and uncertainty.
5. Two layout options with pros and cons.
6. Indicative cost breakdown and payback method.
7. Structural, electrical, fire, waterproofing, and regulatory risks with mitigations.
8. Data that must be verified before procurement.”

**Improvement:** The prompt supplies the location, number and types of buildings, budget, and grid arrangement. It also asks for assumptions and a verification plan, reducing the risk of unsupported estimates.

### Prompt v3 — Refined prompt with constraints and deliverables
“Using the same four-building campus in Mangalore, India, optimize a grid-connected, net-metered rooftop solar project within a total budget of ₹25,00,000.

Before calculating, list missing information and do not invent it. Use verified site measurements and clearly cited solar-resource, equipment, tariff, and regulatory sources when available.

Use these site inputs for each building:
- Measured roof dimensions and roof type: [provide survey]
- Structural load limit certified by a structural engineer: [kg/m²]
- Obstacle and tree shading survey: [heights and shade periods]
- Reserved roof area: [m²]
- Maintenance access corridors and setbacks: [m]
- Roof orientation, slope, and condition: [survey]
- Electricity consumption and tariff: [12 months of bills]
- Applicable grid interconnection and net-metering requirements: [utility approval]

Required deliverables:
1. A table showing each building's gross roof area, reserved area, usable area, feasible capacity (kWp), estimated annual generation (kWh), cost, and payback.
2. Three alternatives: (A) maximum energy, (B) lowest lifecycle cost, and (C) balanced design, each with pros and cons.
3. A budget breakdown including modules, inverters, mounting, cabling, protection, installation, approvals, and contingency.
4. A structural and electrical safety checklist.
5. A regulatory and utility interconnection checklist.
6. A bill of materials at a preliminary level and an operation-and-maintenance plan.
7. A milestone-based implementation timeline.
8. Acceptance criteria for energy yield, safety, workmanship, monitoring, and documentation.

Respect the ₹25,00,000 budget. Treat a payback period of four years or less as a target to test, not a guaranteed result. If the target is infeasible, explain why and present the best achievable alternative. Show formulas, units, assumptions, source dates, and uncertainty.”

### How the engineering estimates should be calculated

**1. Usable roof area**

For each building:

Usable roof area = Gross roof area − reserved areas − access/setback areas − unsuitable or persistently shaded areas.

The survey must account for roof geometry, obstacles, safe walkways, drainage, and equipment access. The structural engineer must confirm allowable loading before installation.

**2. Preliminary installed capacity**

A first estimate can use:

PV capacity (kWp) = Usable module area (m²) × Module power density (kWp/m²).

The actual layout must use the selected module dimensions and rated power, row spacing, tilt, orientation, and shading analysis. Do not equate the entire roof area with module area.

**3. Annual energy generation**

A preliminary estimate can be expressed as:

Annual energy (kWh) = Installed capacity (kWp) × Specific yield (kWh/kWp/year).

Specific yield must be estimated using a suitable solar-resource dataset and a site-specific system-loss model. Shading, temperature, inverter efficiency, wiring, soiling, downtime, and orientation affect the result.

**4. Cost and payback**

Simple payback (years) = Initial project cost ÷ Annual net bill savings.

Annual net savings should be calculated from the energy actually self-consumed and exported, applicable tariff and export-credit rules, fixed charges, and ongoing operation and maintenance costs. Net-metering rules and tariffs must be checked with the relevant electricity distribution utility at the time of project design.

A four-year payback is only achievable if the verified annual net savings are at least one quarter of the initial cost. For a ₹25,00,000 project, that means at least **₹6,25,000 per year** in net savings. This is a mathematical threshold, not a claim that the campus will achieve those savings.

### Three planning scenarios

| Scenario | Main objective | Advantages | Limitations |
|---|---|---|---|
| A — Maximum energy | Use all structurally suitable, unshaded roof area | Highest potential annual generation | May require greater capital and more complex layout |
| B — Lowest cost | Prioritize simpler roofs and lower-cost installation | Lower initial investment and simpler maintenance | May produce less total energy |
| C — Balanced | Optimize lifecycle cost, generation, safety, and maintainability | More practical overall trade-off | Requires careful site and financial comparison |

### High-level implementation timeline

| Phase | Main activity | Completion evidence |
|---|---|---|
| 1 | Roof, structural, shading, and electrical surveys | Approved survey reports |
| 2 | Electricity-bill and tariff analysis | Load and savings assessment |
| 3 | Preliminary layouts and financial comparison | Three scenario comparison |
| 4 | Detailed engineering and approvals | Signed drawings and utility approvals |
| 5 | Procurement and installation | Inspection and installation records |
| 6 | Testing and commissioning | Electrical test and commissioning reports |
| 7 | Monitoring and maintenance | Performance reports and O&M log |

### Risks and mitigations
- **Structural overload:** Obtain a structural assessment and engineer-approved mounting design.
- **Shading and lower generation:** Conduct a shading survey and use a layout that minimizes avoidable shading.
- **Roof leakage:** Use approved mounting and waterproofing details suitable for the roof type.
- **Electrical hazards:** Use qualified installers, appropriate protection, earthing, isolation, and compliant wiring.
- **Regulatory delays:** Confirm current utility interconnection and net-metering rules before procurement.
- **Unrealistic payback:** Use actual electricity bills, tariff rules, quotations, and conservative generation estimates.
- **Poor long-term performance:** Provide monitoring, cleaning, inspection, and maintenance responsibilities.

### Acceptance criteria
The project should be accepted only when:
1. Structural and electrical designs have the required professional approvals.
2. Installation complies with applicable electrical and utility requirements.
3. The installed capacity and equipment match approved drawings and specifications.
4. Commissioning and protection tests pass.
5. Monitoring is operational and energy production can be recorded.
6. Actual performance is compared with a documented, weather-adjusted generation estimate.
7. The final cost is within the approved budget or has formally approved changes.
8. Operation, maintenance, warranties, and safety documentation are handed over.

### Final analysis of prompt refinement
- **v1** identifies the goal but is too broad to produce a dependable engineering plan.
- **v2** adds location, building count, roof types, budget, and a structured feasibility process.
- **v3** adds site-specific inputs, explicit deliverables, safety and regulatory checks, and rules against inventing missing data.

**Best prompt:** v3, because it makes the output measurable and comparable while distinguishing known facts from missing site information. It also treats the four-year payback as a target to evaluate rather than an unsupported promise.

---

## Overall Assignment Conclusion

Prompt engineering is the practice of writing instructions that clearly communicate a task, context, audience, constraints, and expected output. Across these eleven activities:

- Clear prompts produce more focused responses than vague prompts.
- Zero-shot prompts are useful for direct questions; one-shot and few-shot prompts demonstrate desired patterns.
- Structured, checkable calculations help make technical answers easier to verify.
- Refinement and role instructions adapt explanations to different audiences.
- Constraints encourage practical engineering ideas.
- Inclusive wording supports ethical communication.
- Diagnostic prompts should include safety boundaries.
- Multilingual prompts are more useful when they request explanations as well as translations.
- Comparing templates reveals that the best prompt depends on the real-world task.
- Engineering prompts should request measurable outputs, state assumptions, and identify missing data instead of fabricating results.

**Final conclusion:** A good prompt is specific, clear, context-aware, and verifiable. AI outputs should still be checked against formulas, source documents, engineering standards, and reliable evidence before they are used in real decisions.
