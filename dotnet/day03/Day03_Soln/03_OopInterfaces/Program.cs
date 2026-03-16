// interface ISpellChecker
//      bool CheckSpelling(word);
// class EnglishSpellChecker
// class FrenchSpellChecker
// class SpanishSpellChecker
// class Editor
//      - spellChecker
//      - Open()
//      - Validate()
//      - Save()

using System.Diagnostics.Tracing;

namespace _03_OopInterfaces
{
    interface ISpellChecker
    {
        //int data = 2; // Error: C# interfaces cannot have fields or constructors or other methods
        // by default each method in interface is abstract and public
        /*public abstract*/ bool CheckSpelling(string word);
    }
    class EnglishSpellChecker : ISpellChecker
    {
        // interface implementation (not overriding) 
        public bool CheckSpelling(string word) {
            Console.WriteLine($"English word spell check: {word}");
            return true; 
        }
    }
    class FrenchSpellChecker : ISpellChecker
    {
        public bool CheckSpelling(string word)
        {
            Console.WriteLine($"French word spell check: {word}");
            return true;
        }
    }
    // SpanishSpellChecker ...

    class Editor
    {
        // fields
        private ISpellChecker _spellChecker;
        // methods
        public Editor(ISpellChecker spellChecker)
        {
            this._spellChecker = spellChecker;
        }
        // Assignment: setter property for spellChecker ...
        public void Open()
        {
            Console.WriteLine("Opening document...");
        }
        public void Validate()
        {
            Console.WriteLine("Validating document...");
            //foreach(string word in text)
                if( _spellChecker != null ) 
                    _spellChecker.CheckSpelling("word");
        }
        public void Save()
        {
            Console.WriteLine("Saving document...");
        }
    }
    internal class Program
    {
        static void Main(string[] args)
        {
            //Editor editor = new Editor(new EnglishSpellChecker());
            Editor editor = new Editor(new FrenchSpellChecker());
            editor.Open();
            // modify doc
            editor.Validate();
            editor.Save();
        }
    }
}
