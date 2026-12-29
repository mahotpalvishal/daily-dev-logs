# what is transformer
- understands the user text and based on the pre trained data it generates new data, using attention mechanism.
- It keeps attaching the new response to older response to keep generating new possiblities. 

# Tokens and Tokenization 
- Whenever we give inputs to LLM, it converts text in small forms "chunks" {list of strings}, which is called tokens.
- These text are assigned with some unique id known as token id "unique for each word".
- These list of ids, are used by LLms to generate new related id which coresponds to output tokens, this process is called tokenisation.

# Context Window
- How many tokens can be entered at a point of time in LLMs.
- All models charges on the basis of tokens, so we set maximum number of tokens per call before sending to LLM.
