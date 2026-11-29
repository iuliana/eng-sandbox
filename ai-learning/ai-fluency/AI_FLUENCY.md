# Introduction

**AI Fluency** means working with AI effectively, efficiently, ethically, and safely.

**Most AI failures** trace back to description, discernment, or diligence failures made earlier.

AI is 

* a capable, but very literal collaborator
* a collaborator that sometimes gets creative and ignores your original instructions 
* it is fast, it is knowledgeable, it does not get tired - sure it gets its wires crossed quite often
* needs clear tasks, context (why you are building something) and feedback (very specific when it gets something wrong)

Learning AI means learning to manage this collaborator well: learning when to step in, when to let it run. how to give it the right brief.

Approach AI with confidence and intentionality.
How to leverage it to move faster without losing the judgement that makes what you build actually good.
Apparently AI is supposed to helo you own the full building process _(Ha, ha, ha!!!!!!)_ not just the coding slice in the middle.

----

## 4D Framework 

4D, or 4-Dimensional, Framework is built on the belief that today’s students must develop in four dimensions (4D) – Knowledge, Skills, Character, and Meta-Learning – to thrive personally and contribute meaningfully to society.

Traditional education has historically focused primarily on **Knowledge**, with content like mathematics, reading, and writing. However, with the rise of artificial intelligence and instant access to information, Knowledge alone is no longer sufficient. Although attention is being given to developing students’ **Skills** and **Character**, teaching any dimension in isolation limits its value.

![01-4d_abstract.png](images/01-4d_abstract.png)

## 4D Framework for Working wit AI

* **Delegation** 
  * decomposing a problem into parts and deciding what role does AI play at each stage
  * delegating implementation to AI is fine _(!??)_
  * delegating judgment is not advised
* **Description** 
  * every input (user voice, product requirements, technical specs) makes into the implementation
  * any missing input or context cascades downstream
  * builders must own every aspect of description
* **Discernment** 
  * How you evaluate what AI gives you - does it run, does it run well, does it solve the right problem, is it actually good to use and is it responsible (what does 'is it responsible' even mean here?)
  * AI has blind spots
    * can generate code that runs well locally but cracks under production loads
    * can generate functional UI, but confusing
  * **catching gaps in AI outputs before users do**
* **Diligence**
  * **full ownership of the outcome** _(Ha, ha, ha!!!!!!)_
  * Prototype freely, ship selectively!
  * Be willing to scrap something you've built when evidence says it isn't right

### How to Engage with AI Effectively

Day-to-day interactions with AI

**Inner loop** - describe & discern - you describe what you need AI to help you with, and you discern _(why not decide !?)_ if it meets your expectations

**Description:**

* what you want (give examples, refine requests)
* desired outputs
* format
* audience
* style

**Discernment:**

* thoughtfully and critically evaluate your AI collaborator
* is it accurate
* does the language reflects how people talk about this topic
* loom at how AI got there
* does not mean accepting or rejecting AI output, put iterate to make sure you get where you want to go
* questioning AI's reasoning, checking facts, identifying missing context

Description and Discernment work together in a loop: define what you need, evaluate what you get and refine your description based on that evaluation _(until you are out of tokens that is)_

**Outer loop** - delegation & diligence - everything that happens in workplace, community and life around the use of AI - **what are your ethical responsibilities to ensure you are proceeding intentionally and responsibly?** _(I guess just like in case of pollution, we make the plastic, we sell you the plastic, but it is your responsibility to make sure it is recycled and save the plant from it)_


* **Delegation**
* **Diligence** - right from the site: **Diligence means owning the final result fully, regardless of AI’s role.** _(Ha, ha, ha!! These guys really want to ditch the entire responsibility.)_

![02_4d_ai.png](images/02_4d_ai.png)

----

## How AI Works

What is Generative AI?

Traditional AI can analyze and categorize - e.g. read emails and mark as spam.

Generative AI creates new content.

LLMs like Claude are a prominent type of generative AI. 

* LLM 
  * "Language models" they are "trained" to predict and generate human language. 
  * "Large" - they contain billions of parameters (mathematical values that determine hos the model processes information)

The three pillars of the AI emergence:

* **Algorithms** 
  * neural networks
  * transformers
* **Data**
  * articles and websites
  * code and multimodal content
* **Computation**
  * GPUs
  * TPUs
  * Computing clusters

## How AI is Trained

* Pretraining: ingest the data, connect its pieces. At the end of this phase the model is a very competent literal document completer.
* Fine-tuning: configured to follow instructions, provide helpful responses and avoid generating harmful content. This phase requires human interaction.

## Interact with An AI

* provide a prompt - a piece of text hat the model reads and then continues based on its recorded patterns, it generates new text  that statistically follows from what you've written

There is a practical limit on how much information the LLM can consider at once, known as the **context window** (the AI memory). It includes:

* your prompts
* the AI responses
* any additional information shared during the conversation

AI companies continue to grow the context window to allow for longer documents and conversations, but there will always be limits. _( I guess this is why they want more data centers, right?)_


## What Makes Generative AI so Powerful

* the ability to process vast amounts of information during training
* the ability to adapt based on context
* the ability to emerge new capabilities from scale

## Limitations

* bounded by training data
* affected by the quality of the data => hallucination - statistical errors
* context window affects the quality and accuracy of output
  * limits the size of documents processed
  * limits the capability of remembering conversations

AIs are non-deterministic. _(somewhat unpredictable, you say?)_ This means they are not suitable for building things when consistency and accuracy are critical.

Some LLM interfaces offer settings to control this randomness when needed, often referred to as **temperature**.

Complex reasoning tasks like mathematical or logical problems require multiple steps still give AI models problems. 

Models can be given access to external tools, but still lack specific data  that could allow them to expand the type of problems they can solve.

Addressing the limitations:

* Retrieval Augmented Generation (RAG) - connect models to external knowledge and data sources
* Expanding Ability to Use Tools
* Improve Reasoning capabilities

| Humans Provide    | AI provides          |
|-------------------|----------------------|
| Critical thinking | Speed                |
| Judgment          | Scale                |
| Creativity        | Pattern Recognition  |
| Ethical oversight | Processing abilities |

----


## Delegation & the Builder's Toolkit

* decompose the problem into something that you can actually build
* what role does AI plat at each stage
* imagine yourself as a team lead and AI is your team
  * frame the problem so everybody understand what they are solving
  * set goals so the team knows what good looks like
  * decide what to tackle first
  * you know which decisions to make themselves and which ones to hand off

The Builder's Toolkit has 6 capabilities

* **Empathy** - figuring out what the client needs, not what they want, what will truly help their work. Talk to the customer, find out what frustrates them.
* **Design** - what should we build and why? Weigh trade-offs, make bets, decide what matters. Make a judgment call. AI can only generate options, and you make a decision about which option fits your problem. _(from datasets already ingested, so do not expect innovation)_
* **Architecture** - how it should be structured, AI knows patterns, but not circumstances, nor constraints, tem skills, or what you need to change 6 months from now
* **Implementation** 
  * AI is very good a writing code _(really?)_ This is he capability you should delegate most aggressively. _(But what if you are not good at reading other's people code, then how will you validate what the AI produces?)_
  * To maximize the chances AI produces something good, you need to enter this phase with clearly defined tests and success checkpoints
* **Judgement** 
  * does it actually work? 
  * Is it actually good? 
  * Would you put your name on it? _(hell no!)_
  * AI can tell you if it runs, but not if it does the right thing, whether the edge cases matter, or if you solved a real problem at hand
  * Requires your **expertise, standards and perspective**. _(How do you get expertise, standards and perspective? Through experience, a lot of years of experience in building the things AI is building. And this here my darling, is **the paradox**.)_
* **Shipping**
  * Getting the product to users
  * Communicate, measure, iterate
  * AI can draft release notes, but it does not understand the user experience _(Surprisingly, in the past neither did the architects and people building things for the public, this is why we have the most annoying banking apps and forms for almost anything.)_

Essentially:

* make sure you know who you are building the tool for
* frame problems clearly
* define what success means
* inspect the results skeptically
* keep judgement calls in your hands
* **learn to tell the difference between code that runs and code that matters** _(there is the paradox again)_

![03_builders_toolkit.png](images/03_builders_toolkit.png)

**Key takeaways**

* **Delegation** means decomposing the problem first, then deciding what AI handles at each step.
* **Write acceptance tests before code**. They give you and AI a shared definition of done.
* As AI accelerates implementation, your value shifts to **framing problems and raising the bar**.

----

## Describing what users need

Empathy + Design + Architecture => Description

4 steps:

* **user voice** - what a personal says, how they do, connect with the use, understand their need
* **product requirement** - make decisions based on what you learn in your empathy work, concrete criteria
* **technical spec** -  web app, which stack
* **AI instruction** - specific, contextualized instructions, clearly defined edge cases, define all assumptions (such as which stack to use, tests and success points)

The more thoughtful the description, the better the output. _(The more tokens you need to pay for)_

You need to write:

- product requirements
- technical specs
- tests
- prompts

## Discernment for code

* **Function Integrity**
  * Does it work?
  * Does it have bugs?
  * Does it have security holes?
  * Did it take into account patient priority? _(No, because I was not told that this was a thing)_
  * Test cases:
    * functional tests
    * unit tests
    * integration tests
    * regression tests
    * edge cases
  * ask the AI to write tests at the same time with the code
  * Common failure: Code that passes unit tests but breaks on real data the prompt never covered
* **Production Readiness**
  * Does it actually work well? - Performance, scalability, reliability
  * What happens under load?
  * When happens when hundreds of people refresh at the same time? - Ask AI to stress test its own output
  * Have it generate production scenarios
  * ask it what production assumptions does this code make?
  * Common failure: Smooth in dev, broken under load or behind a real infrastructure stack
* **Problem fit**
  * Does it solve the actual problem?
  * Common failure: Technically complete feature that addresses the prompt but misses the underlying need
* **Experience quality**
  * is it actually good?
  * is the experience clear, intuitive, accessible?
  * Common failure: Generic UI patterns that technically work but feel uninvested — confused or frustrated users
* **Responsible impact**
  * Is it responsible?
  * Bias, privacy, unintended consequences
  * Make sure code doesn't propagate harmful assumptions _(Longer wait times for certain demographics? Who 'tf thought, I'm going to tweak my algorithm to show bigger weight time for patients name Lakeesha?)_
  * question all assumptions
  * Common failure: AI-generated content presented as authoritative, or a demographic left out by default

**Taste is a builder skill.** AI delivers functional_(you wish!)_. Making it worth using is on you.

## Discernment for user experience

* **Clarity** - users need to be able to use your product.Every element should instantly communicate its purpose. Users shouldn’t have to guess what a button does or what a field means.
* **Hierarchy and progressive disclosure** - Visual weight should match information priority. The most important thing should look the most important.
* **Accessibility as a baseline** - About 1 in 5 people has a disability — visual, cognitive, or neurological. AI generates for the median user. Small text, color-only signals, and jargon quietly exclude everyone else.
* **Feedback and responsiveness** - When something breaks, users need to know what happened, what to do next, and how to get help. A raw error code answers none of those questions.

## Diligence

* **Verification**
* **Transparency** - common AI mistakes
  * deprecated API used confidently
  * Code that is locally clean, but inconsistent with teh codebase
  * Invented behaviour for uses cases that you never specified
  * AI may recommend libraries or APIs that are outdated or don’t exist
  * AI can generate code that runs but misses the intended problem
  * AI has predictable blind spots like concurrency, caching, and race conditions
* **Understanding** - you can ask the AI to explain the code

Engineering best practices

* Tests
* Observability
* Feature flags


----

## Build Your Builder Brief

### Self Reflection

Before opening any AI tool, write down your answers to these four questions:

* What are you building right now, or planning to build? Name the product, the users, and the problem it solves.
* What’s your role — and what are you personally responsible for shipping?
* Where do you already use AI? Where have you avoided it, and why?
* Complete this sentence: “If AI could handle _____, I could spend more time on ____, which is where the most important decisions get made.”

### Build your brief with AI

Open Claude (or any AI assistant). Tell it you’re a builder, and you want to create a reusable context document for future AI collaboration. Share your Part I answers and ask it to draft a brief you can paste into future sessions.

Key areas to cover: what you’re building and who it’s for, your role and what you own, your constraints (team size, stack, timelines, non-negotiables), and where you want AI involved — and where you don’t.

Review it together and add anything missing. Request a format that’s easy to copy and reuse. This is your builder brief for the course.

### Lesson Reflection

* When you completed the sentence "If AI could handle ___, I could spend more time on ___" — what did that reveal about where your energy is going versus where it should be?
* In your builder brief, what constraints or values did you name that most AI interactions have been missing?

## References

* [https://4dedu.org/4d_framework](https://4dedu.org/4d_framework/)


## TODO

* Check out the AI fluency framework and foundations course on Anthropic Academy

## Conclusions

Using an AI generated persona is ... a choice.
The voice and the presentation overall is a copy of the Amazon training videos. Just as plain, full of platitudes and just as boring.
