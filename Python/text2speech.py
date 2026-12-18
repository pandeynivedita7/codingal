import speech_recognition as sr # Imports the speech_recognition library for converting speech to text.

import pyttsx3 # Imports the pyttsx3 library for text-to-speech conversion.

from googletrans import Translator  # Google Translate API # Imports the Translator class from googletrans for language translation.



# Initialize text-to-speech engine

def speak(text, language="en"): # Defines a function 'speak' to convert text to speech, taking text and an optional language (defaulting to English).

    engine = pyttsx3.init() # Initializes the pyttsx3 text-to-speech engine.

    engine.setProperty('rate', 150)  # Speed of speech # Sets the speech rate to 150 words per minute.

    voices = engine.getProperty('voices') # Gets a list of available voices from the engine.

    

    # Set voice for English or other language if supported by pyttsx3

    if language == "en": # Checks if the specified language is English.

        engine.setProperty('voice', voices[0].id)  # Default English voice # If English, sets the voice to the first available voice (usually an English one).

    else: # If the language is not English.

        engine.setProperty('voice', voices[1].id)  # Fallback to another voice if available # Sets the voice to the second available voice as a fallback.

    

    engine.say(text) # Queues the given text to be spoken by the engine.

    engine.runAndWait() # Blocks until all queued speech is finished.



# Speech-to-Text: Recognize spoken language (English)

def speech_to_text(): # Defines a function 'speech_to_text' to recognize spoken English.

    recognizer = sr.Recognizer() # Initializes the Recognizer class from speech_recognition.

    with sr.Microphone() as source: # Uses the default microphone as the audio source.

        print("???? Please speak now in English...") # Prompts the user to speak.

        audio = recognizer.listen(source) # Listens to the audio input from the microphone.



    try: # Starts a try block to handle potential errors during recognition.

        print("???? Recognizing speech...") # Indicates that speech recognition is in progress.

        text = recognizer.recognize_google(audio, language="en-US")  # Use English for speech recognition # Uses Google's speech recognition service to convert audio to text in English.

        print(f"✅ You said: {text}") # Prints the recognized text to the console.

        return text # Returns the recognized text.

    except sr.UnknownValueError: # Catches the error if speech is unintelligible.

        print("❌ Could not understand the audio.") # Informs the user that the audio was not understood.

    except sr.RequestError as e: # Catches errors related to the Google Speech Recognition API service.

        print(f"❌ API Error: {e}") # Prints the API error message.

    return "" # Returns an empty string if recognition fails.



# Translate text using Google Translate API

def translate_text(text, target_language="es"):  # Default target language is Spanish (es) # Defines a function 'translate_text' to translate text, defaulting to Spanish.

    translator = Translator() # Initializes the Google Translator.

    translation = translator.translate(text, dest=target_language) # Translates the given text to the target language.

    print(f"???? Translated text: {translation.text}") # Prints the translated text.

    return translation.text # Returns the translated text.



# Display language options to the user

def display_language_options(): # Defines a function to display available translation languages.

    print("???? Available translation languages: ") # Prints a header for language options.

    print("1. Hindi (hi)") # Displays Hindi option.

    print("2. Tamil (ta)") # Displays Tamil option.

    print("3. Telugu (te)") # Displays Telugu option.

    print("4. Bengali (bn)") # Displays Bengali option.

    print("5. Marathi (mr)") # Displays Marathi option.

    print("6. Gujarati (gu)") # Displays Gujarati option.

    print("7. Malayalam (ml)") # Displays Malayalam option.

    print("8. Punjabi (pa)") # Displays Punjabi option.



    # User selects language

    choice = input("Please select the target language number (1-8): ") # Prompts the user to select a language by number.

    language_dict = { # Creates a dictionary mapping user choices to language codes.

        "1": "hi", # Hindi language code.

        "2": "ta", # Tamil language code.

        "3": "te", # Telugu language code.

        "4": "bn", # Bengali language code.

        "5": "mr", # Marathi language code.

        "6": "gu", # Gujarati language code.

        "7": "ml", # Malayalam language code.

        "8": "pa" # Punjabi language code.

    } # End of language_dict

    

    return language_dict.get(choice, "es")  # Default to Spanish if invalid input # Returns the language code based on user's choice, defaulting to Spanish ('es') if the input is invalid.



# Main function to combine all steps

def main(): # Defines the main function to orchestrate the translation process.

    # Step 1: Display language options and get user's choice

    target_language = display_language_options() # Calls display_language_options to get the user's chosen target language.

    

    # Step 2: Speech-to-Text (recognizing English speech)

    original_text = speech_to_text() # Calls speech_to_text to get spoken input from the user.

    

    if original_text: # Checks if speech recognition was successful (i.e., original_text is not empty).

        # Step 3: Translate to selected target language

        translated_text = translate_text(original_text, target_language=target_language) # Calls translate_text to translate the recognized text.

        

        # Step 4: Text-to-Speech (Translate output and speak it)

        speak(translated_text, language="en")  # Speak the translation in English # Calls speak to convert the translated text to speech (in English).

        print("✅ Translation spoken out!") # Confirms that the translation has been spoken.



if __name__ == "__main__": # Ensures that main() is called only when the script is executed directly.

    main() # Calls the main function to start the program.