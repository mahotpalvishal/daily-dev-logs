text = "Who is PM of India ? "
import tiktoken
tokenizer = tiktoken.encoding_for_model(model_name="gpt-4")
tokenIds = tokenizer.encode(text)
tokenIds

resultIds = [15546, 374, 5975, 315, 6890, 949, 220]
result = tokenizer.decode(resultIds)
result