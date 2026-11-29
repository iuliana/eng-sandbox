# AI Introduction

## What are Lotka-Volterra systems?

Lotka-Volterra systems are computational systems modelling Lotka-Volterra models. The Lotka–Volterra model is defined as a mathematical representation of the dynamics between two interacting species, typically a predator and its prey, where population changes are expressed through a set of first-order, nonlinear differential equations.In this model, the population size of the predator negatively affects the prey population, while the prey population positively influences the predator population.

---

## What are Neural Networks(CRNNs)?

CRRNs stands for Convolutional Recurrent Neural Networks. CRNNs bring together the power of two types neural networks: Convolutional Neural Networks (CNNs) and Recurrent Neural Networks (RNNs) to process data.
A Convolutional Neural Network learns to detect shapes and features within an image
A Recurrent Neural Network is good at processing sequences of data such as audio clips, time-series data, and text. By using both in combination, CRNNs have proven to be highly successful in various image and audio processing tasks.
A CRNN essentially comprises three layers:
- a convolutional layer - responsible for feature extraction
- a recurrent layer - captures the temporal dependencies between frames
- a connectionist temporal classification (CTC) layer - handles the end-to-end training of the network

---

## What is a Computational System?

Computation is a general term for any type of information processing that can be represented mathematically. This includes phenomena ranging from simple calculations to human thinking. A device able to make computations is called computational system.

It is showed a review of the most important and recent results related to spatio-temporal coding and it is suggested the possibility to use continuous recurrent neural networks (CRNNs) (that can be used to model non-linear systems, in particular Lotka-Volterra systems) in order to find out a way to model simple cognitive systems from an abstract viewpoint.

---

## What is AI?

Artificial intelligence (AI) is the capability of computational systems to perform tasks typically associated with human intelligence, such as learning, reasoning, problem-solving, perception, and decision-making.

---

## What is an (AI) agent?

An artificial intelligence (AI) agent (also referred to as compound AI systems or agentic AI) is a system that autonomously performs tasks by designing workflows with available tools.
At the core of AI agents are large language models (LLMs). For this reason, AI agents are often referred to as LLM agents.

LLMs provide the support necessary for an AI agent to understand natural language. This means tasks to be resolved can be given in natural languages.
You give an AI agent a task. The AI agent  engages in reasoning and planning, figuring out the steps and tools he needs to perform the task.
An AI Agent is an AI model capable of reasoning, planning, and interacting with its environment.


An Agent is a system that leverages an AI model to interact with its environment in order to achieve a user-defined objective. It combines reasoning, planning, and the execution of actions (often via external tools) to fulfil tasks.

An agent has 2 parts:

- the brain - the AI Model - handles reasoning and planning. It decides which Actions to take based on the situation.
- the body - capabilities and tools - everything the Agent is equipped to do.

The scope of possible actions depends on what the agent has been equipped with.
 
- Simple processor - Agent output has no impact on program flow process_llm_output(llm_response)
- Router - Agent output determines basic control flow if llm_decision(): path_a() else: path_b()
- Tool caller - Agent output determines function execution run_function(llm_chosen_tool, llm_chosen_args)
- Multi-step Agent - Agent output controls iteration and program continuation while llm_should_continue(): execute_next_step()
- Multi-Agent - One agentic workflow can start another agentic workflow if llm_trigger(): execute_agent()

The most common AI model found in Agents is an LLM (Large Language Model), which takes Text as an input and outputs Text as well.
A Vision Language Model (VLM), which is like an LLM but also understands images as input.
LLMs are amazing models, but they can only generate text.
ChatGPT has been trained on vast amount of text, but can generate images by relying on tools.
Example: You can write an agent to send emails for you - just write a tool to send emails and have it use it. The LLM, will generate code to run the tool when it needs to, and thus fulfil the desired task. The design of the Tools is very important and has a great impact on the quality of your Agent.

An Action can involve the use of multiple Tools to complete.
