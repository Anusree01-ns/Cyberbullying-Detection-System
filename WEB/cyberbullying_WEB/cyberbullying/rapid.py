# import pandas as pd
# from rapidfuzz import process, fuzz  # RapidFuzz is much faster!

# # Load dataset
# df = pd.read_csv("cyberbullying_tweettss.csv")  # Ensure correct file path

# # Convert all text to lowercase for comparison
# df["tweet_text"] = df["tweet_text"].astype(str).str.lower()

# # Function to check if a comment is bullying or not
# def check_bullying(comment):
#     comment_lower = comment.lower()  # Convert input to lowercase
    
#     # Find the closest match using RapidFuzz (much faster than FuzzyWuzzy)
#     closest_match, similarity_score, _ = process.extractOne(
#         comment_lower, df["tweet_text"].values, scorer=fuzz.token_sort_ratio
#     )
    
#     # Define a similarity threshold (e.g., 70% confidence)
#     threshold = 59 
#     if similarity_score >= threshold:
#         # Get category of the matched text
#         category = df.loc[df["tweet_text"] == closest_match, "cyberbullying_type"].values[0]
        
#         if category == "not_cyberbullying":
#             print(f"✅ Closest match: '{closest_match}' (Similarity: {similarity_score}%) → Not Bullying")
#             return "Not Bullying"
#         else:
#             print(f"⚠️ Closest match: '{closest_match}' (Similarity: {similarity_score}%) → Bullying")
#             return "Bullying"
    
#     # Default response if no close match is found
#     print(f"⚠️ No close match found (Similarity: {similarity_score}%). Assuming Bullying.")
#     return "Bullying"

# # Example usage
# # user_input = input("Enter a comment to check for bullying: ")
# # result = check_bullying(user_input)
# # print(f"Final Decision: {result}")






















# ==================================new code====================================

import pandas as pd
import re
from difflib import get_close_matches

# Load dataset
df = pd.read_csv("cyberbullying_tweettss.csv")  # Ensure correct file path

# List of words that are commonly used in bullying
bullying_keywords = [
    "ugly", "stupid", "idiot", "dumb", "loser", "retarded", "sucks", "fat", "fatty", "kill", 
    "die", "worthless", "fool", "bitch", "asshole", "moron", "weak", "failure", "freak", 
    "weirdo", "creep", "disgusting", "lame", "mental", "retard", "bastard", "slut", "bitch", 
    "psycho", "mentally ill", "screw up", "nothing", "scum", "ugly", "skinny", "wimp", "tard", 
    "pity", "embarrassment", "gross", "dork", "douche", "clown", "crybaby", "whore", "nobody", 
    "pathetic", "shut up", "loser", "shame", "annoying", "freak", "retarded", "hopeless", 
    "reject", "hopeless freak", "good for nothing", "broken", "stupid face", "ugly face", 
    "weird", "disaster", "ruined", "liability", "garbage", "idiotic", "silly", "failure", 
    "pointless", "abnormal", "brain dead", "no brain", "clueless", "outcast", "expendable", 
    "burden", "nothing but a joke", "trash", "no talent", "waste of time", "ridiculous", 
    "pathetic excuse", "ugly ass", "dumb ass", "mental case", "defective", "worthless liar", 
    "losing", "undone", "unwanted", "hopeless case", "ugly loser", "can't be fixed", 
    "sad sack", "crybaby", "deadbeat", "useless", "unlovable", "invisible", "helpless", 
    "disappointment", "whiny", "maniac", "sickening", "junk", "vile", "pathetic excuse for a person", 
    "good for nothing", "good riddance", "nobody cares", "no one will miss you", "can't do anything right", 
    "fail", "you suck", "can't fix you", "useless piece of shit", "nothing special", "stupid freak", 
    "no friends", "no one likes you", "misfit", "annoying little shit", "dumb little kid", "stupid loser", 
    "freak of nature", "broken person", "you'll never succeed", "too dumb to understand", "empty", 
    "pointless waste", "ugly duckling", "you're nothing", "you don't belong", "loser mentality", 
    "nothing to offer", "pathetic excuse for a human", "you'll never change", "irrelevant", "worthless soul", 
    "horrible person", "unwanted burden", "nothing to live for", "nothing but a problem", "waste of space", 
    "can't even", "disgusting human", "no future", "undesirable", "no hope", "can't fit in", 
    "incompetent", "just go away", "embarrassment", "mental disaster", "ugly freak", "total failure", 
    "never good enough", "stupid worthless", "unworthy", "annoying crybaby", "dirtbag", "asswipe", 
    "broke loser", "worthless idiot", "out of place", "pathetic loser", "unworthy of love", 
    "unfit for society", "irrelevant person", "a waste", "nothing to offer", "unnecessary", 
    "mentally broken", "no potential", "pathetic waste of air", "pointless existence", "broken soul", 
    "failure at life", "zero value", "not worth the effort", "no hope left", "hopeless idiot", 
    "silly little loser", "no self-respect", "pathetic waste of time", "just a disappointment", 
    "irreparably broken", "insignificant", "ugly waste", "good for nothing freak", "total mess", 
    "weakling", "worthless piece", "mentally destroyed", "morally bankrupt", "annoying freakshow", 
    "a joke", "life's failure", "incompetent freak", "screwed up", "loser by nature", "waste of life", 
    "hopeless individual", "pathetic freak", "utter failure", "helpless freak", "stupid freakshow", 
    "mentally retarded", "no future ahead", "don't deserve to exist", "pathetic sack of shit", 
    "no one cares about you", "unfit for anything", "shameful disaster", "unfixable", "good for nothing freak",
    # Adding common misspellings and variations
    "bich", "biatch", "b!tch", "b1tch", "bytch", "btch", "azzhole", "a$$hole", "a$$h0le",
    "fuk", "fukin", "f***", "f**k", "fck", "fcuk", "fu*k", "bloody", "sh!t", "sh1t", "s**t",
    "shyt", "bullcrap", "bs", "stfu", "gtfo", "foff", "f off", "dumba$$", "dumbas", "dumba**",
    "cnt", "cnt", "c*nt", "cnut", "stu pid", "id iot", "id1ot", "1diot", "id10t", "!d!ot",
    "hoe", "ho", "h0", "h0e", "wh0re", "sl*t", "sloot", "sl00t", "sl*t", "slt", "trash",
    "garbage", "waste", "disgust", "sicken", "ugly", "fat", "f@t", "ph@t", "phat", "fatty",
    "fatso", "obesee", "obese", "pig", "cow", "animal", "dog", "b*stard", "bas*ard", "bastered"
]

# Common prefixes and suffixes for insults
insult_affixes = ["f***ing", "f**king", "f*cking", "frickin", "fricking", "freaking", "damn", 
                 "bloody", "mother", "mf", "m-f", "absolutely", "totally", "completely", "utterly"]

# Function to preprocess text for better matching
def preprocess_text(text):
    # Convert to lowercase
    text = text.lower()
    # Replace common character substitutions
    text = text.replace('0', 'o').replace('1', 'i').replace('3', 'e').replace('$', 's').replace('@', 'a')
    # Remove non-alphanumeric characters
    text = re.sub(r'[^a-zA-Z0-9\s]', '', text)
    return text

# Function to check if a word is similar to any bullying keyword using fuzzy matching
def is_similar_to_bullying_word(word, threshold=0.8):
    # Skip very short words (less than 3 chars) to avoid false positives
    if len(word) < 3:
        return False
    
    # Check for exact matches first
    if word in bullying_keywords:
        return True
    
    # Use fuzzy matching for longer words
    # Get close matches returns a list of close matches to 'word' from 'bullying_keywords'
    close_matches = get_close_matches(word, bullying_keywords, n=1, cutoff=threshold)
    return len(close_matches) > 0

# Function to check if a comment is bullying or not
def check_bullying(comment):
    # Preprocess the comment
    processed_comment = preprocess_text(comment)
    
    # Split into words
    words = processed_comment.split()
    
    # Check for bullying phrases (multiple words)
    for phrase in [p for p in bullying_keywords if ' ' in p]:
        if phrase in processed_comment:
            bullying_ratio = 1.0  # Found a multi-word bullying phrase
            print(f"⚠️ The comment contains bullying phrase: '{phrase}'")
            print(f"⚠️ The comment is classified as Bullying (Bullying Ratio: 1.00)")
            return "Bullying"
    
    # Check for individual words
    bullying_words = []
    for word in words:
        # Check each word against the bullying keywords with fuzzy matching
        if is_similar_to_bullying_word(word):
            bullying_words.append(word)
    
    # Also check for insult combinations like "f***ing idiot"
    for i in range(len(words) - 1):
        if words[i] in insult_affixes and is_similar_to_bullying_word(words[i+1]):
            if words[i+1] not in bullying_words:  # Avoid double counting
                bullying_words.append(words[i+1])
            # Mark the prefix as a bullying term too
            if words[i] not in bullying_words:
                bullying_words.append(words[i])
    
    # Calculate the bullying ratio
    total_words = len(words)
    if total_words == 0:
        return "Not Bullying"  # Avoid division by zero for empty comments
    
    bullying_count = len(bullying_words)
    bullying_ratio = bullying_count / total_words
    
    # A comment is considered bullying if any bullying words are found AND 
    # the ratio is above the threshold OR if there are multiple bullying words
    threshold = 0.08  # Lowered from 0.1 to catch shorter messages
    
    # If we have at least one bullying word
    if bullying_count > 0:
        # Decide if it's bullying based on either ratio or absolute count
        if bullying_ratio >= threshold or bullying_count >= 2:
            print(f"⚠️ The comment is classified as Bullying (Bullying Ratio: {bullying_ratio:.2f})")
            print(f"⚠️ Detected bullying words: {', '.join(bullying_words)}")
            return "Bullying"
    
    print(f"✅ The comment is classified as Not Bullying (Bullying Ratio: {bullying_ratio:.2f})")
    return "Not Bullying"

# # Example usage
# if __name__ == "__main__":
#     user_input = input("Enter a comment to check for bullying: ")
#     result = check_bullying(user_input)
#     print(f"Final Decision: {result}")