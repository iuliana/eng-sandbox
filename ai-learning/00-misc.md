# How to work with AIs

* **Caveman theory**: AIs are not human, they do not need pleasantries. Keep prompts concise.
    * No greetings
    * No apologies
    * No filler context, no need to tell them what you tried, and for how long
    * No closing remarks
    * Verbs only where possible, eg: fix, summarise, rewrite shorter, find the bug, make it casual
    * Use symbols not words, eg: "compare option A and B", use instead "A vs B?"
    * **the only exception**: complex creative work
* Ask for frameworks 
    * give me a checklist I can run every time I need to [x]
    * give me the three questions I should ask before making any decision about [x]
    * give me a mental model for thinking about [x] category of problem
    * what would a framework for evaluating [x] look like
      Best resource is usually a small project with a feedback loop.
* Courses and lists help, but it is easy to collect resources instead of learning. For AI product building, a useful path is…
    * learn basic prompting and evals
    * build one tiny RAG/search project
    * add structured outputs
    * add one tool call
    * add logging
    * add human approval before actions
    * test failure cases
    * write down what broke
* The resources that helped me most are the ones tied to an actual build. Good categories to look for…
    * LLM evals
    * RAG/retrieval basics
    * tool calling
    * prompt/version management
    * agent safety and permissions
    * product workflow design

The best question is not “what should I learn?”

It is…

What small AI workflow can I build this week that teaches me one real failure mode?
