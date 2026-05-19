package hdm.mi.se2.noniya;

import java.util.ArrayList;

public class Questions {

    // Aufgabentypen: 1 = Multiple Choice, 2 = Texteingabe, 3 = Mehrere Lücken, 4 = Wörter sortieren
    // Deutsche Übersetzungen in Klammern gehören zur Aufgabenstellung

    public static ArrayList<Lessons.Exercise> getSection1() {
        ArrayList<Lessons.Exercise> questions = new ArrayList<>();
        questions.add(new Lessons.Exercise(1, "___ you like alien movies?", "Do", new String[]{"Are", "Do", "Does"}));
        questions.add(new Lessons.Exercise(2, "The hungry zombie ___ (braucht) a brain.", "needs", null));
        questions.add(new Lessons.Exercise(3, "My cat ___ (ist) a ninja. She ___ (fängt) flies in the air.", new String[]{"is", "catches"}));
        questions.add(new Lessons.Exercise(4, "(apple / an / eat / I / every / day)", "I eat an apple every day", null));
        questions.add(new Lessons.Exercise(1, "Which word is an animal?", "Penguin", new String[]{"Table", "Penguin", "Yellow"}));
        questions.add(new Lessons.Exercise(3, "Batman ___ (hat) a cool car, but Superman ___ (kann) fly.", new String[]{"has", "can"}));
        questions.add(new Lessons.Exercise(1, "I want to adopt ___ unicorn.", "a", new String[]{"a", "an", "the"}));
        questions.add(new Lessons.Exercise(2, "The banana is ___ (gelb).", "yellow", null));
        questions.add(new Lessons.Exercise(3, "Every morning, I ___ (wache auf) at 6 am, look in the mirror, and say: I ___ (bin) awesome!", new String[]{"wake up", "am"}));
        questions.add(new Lessons.Exercise(4, "(very / is / the / fast / turtle / not)", "The turtle is not very fast", null));
        return questions;
    }

    public static ArrayList<Lessons.Exercise> getSection2() {
        ArrayList<Lessons.Exercise> questions = new ArrayList<>();
        questions.add(new Lessons.Exercise(1, "The ghost ___ loudly in the old castle.", "screams", new String[]{"screams", "screamed", "screaming"}));
        questions.add(new Lessons.Exercise(4, "(pizza / for / we / breakfast / ate)", "We ate pizza for breakfast", null));
        questions.add(new Lessons.Exercise(3, "Yesterday, while I was walking through the dark and creepy forest, I suddenly saw a huge bear wearing a pink tutu. It ___ (schaute) at me, and I instantly ___ (fühlte) really confused.", new String[]{"looked", "felt"}));
        questions.add(new Lessons.Exercise(1, "Where ___ the dinosaurs?", "were", new String[]{"was", "were", "are"}));
        questions.add(new Lessons.Exercise(3, "To build a time machine, you need some ___ (Kabel) and a lot of ___ (Glück).", new String[]{"cables", "luck"}));
        questions.add(new Lessons.Exercise(1, "Which word is the opposite of 'boring'?", "exciting", new String[]{"lazy", "exciting", "tired"}));
        questions.add(new Lessons.Exercise(2, "Fill in the missing letter for this magic word:\nw i z a r _", "d", null));
        questions.add(new Lessons.Exercise(3, "Last summer, the aliens ___ (landeten) in my garden. They ___ (besuchten) my treehouse, ___ (aßen) all my cookies, and then flew away.", new String[]{"landed", "visited", "ate"}));
        questions.add(new Lessons.Exercise(2, "They ___ (gingen) to the moon last Friday.", "went", null));
        questions.add(new Lessons.Exercise(4, "(did / hide / the / where / treasure / you / ?)", "Where did you hide the treasure?", null));
        return questions;
    }

    public static ArrayList<Lessons.Exercise> getSection3() {
        ArrayList<Lessons.Exercise> questions = new ArrayList<>();
        questions.add(new Lessons.Exercise(2, "I have never ___ (gesehen) a flying pig.", "seen", null));
        questions.add(new Lessons.Exercise(1, "Which word is a synonym for 'huge'?", "gigantic", new String[]{"tiny", "gigantic", "small"}));
        questions.add(new Lessons.Exercise(4, "(has / my / eaten / robot / homework / just / my)", "My robot has just eaten my homework", null));
        questions.add(new Lessons.Exercise(1, "He plays the invisible guitar very ___ (schlecht).", "badly", new String[]{"bad", "badly", "worst"}));
        questions.add(new Lessons.Exercise(1, "I look forward ___ fighting the dragon.", "to", new String[]{"to", "for", "at"}));
        questions.add(new Lessons.Exercise(2, "Professor Dumbledore was walking down the hallway, thinking about all the magical creatures in the world, when he suddenly realized something terrible: He had ___ (vergessen) to put on his socks!", "forgotten", null));
        questions.add(new Lessons.Exercise(1, "By this time tomorrow, the superhero ___ (wird fliegen) to Paris.", "will be flying", new String[]{"will fly", "will be flying", "fly"}));
        questions.add(new Lessons.Exercise(3, "If it ___ (regnet) tomorrow, the vampires ___ (werden bleiben) inside.", new String[]{"rains", "will stay"}));
        questions.add(new Lessons.Exercise(2, "What is the plural of 'mouse' (the animal, not the computer part)?", "mice", null));
        questions.add(new Lessons.Exercise(4, "(never / I / been / have / to / Mars)", "I have never been to Mars", null));
        return questions;
    }

    public static ArrayList<Lessons.Exercise> getSection4() {
        ArrayList<Lessons.Exercise> questions = new ArrayList<>();
        questions.add(new Lessons.Exercise(1, "If I ___ (gehabt hätte) superpowers, I would have stopped the meteor.", "had had", new String[]{"had", "have had", "had had"}));
        questions.add(new Lessons.Exercise(2, "The secret message ___ (wurde geschrieben) by a spy in 1960.", "was written", null));
        questions.add(new Lessons.Exercise(3, "When the police finally kicked down the door to the villain's secret underground lair, the evil genius ___ (war geflohen). However, they found a half-eaten sandwich that he ___ (hatte fallen gelassen) on the floor.", new String[]{"had escaped", "had dropped"}));
        questions.add(new Lessons.Exercise(1, "Despite ___ (sein) a vampire, Count Dracula loves garlic bread.", "being", new String[]{"be", "being", "was"}));
        questions.add(new Lessons.Exercise(4, "(off / please / the / turn / laser / immediately)", "Please turn off the laser immediately", null));
        questions.add(new Lessons.Exercise(1, "Which phrasal verb means 'to explode'?", "blow up", new String[]{"blow out", "blow up", "blow away"}));
        questions.add(new Lessons.Exercise(1, "Hardly ___ (hatte ich) opened the mysterious box when a genie popped out.", "had I", new String[]{"I had", "had I", "did I"}));
        questions.add(new Lessons.Exercise(3, "The zombie apocalypse ___ (ist) a huge problem. If we ___ (nicht finden) a cure, our cities ___ (werden sein) completely overrun.", new String[]{"is", "don't find", "will be"}));
        questions.add(new Lessons.Exercise(2, "He is the wizard ___ wand was broken in the duel.", "whose", null));
        questions.add(new Lessons.Exercise(4, "(better / you / had / run / away / now)", "You had better run away now", null));
        return questions;
    }

    public static ArrayList<Lessons.Exercise> getSection5() {
        ArrayList<Lessons.Exercise> questions = new ArrayList<>();
        questions.add(new Lessons.Exercise(1, "She was completely taken ___ by the magician's disappearing trick.", "in", new String[]{"in", "aback", "over"}));
        questions.add(new Lessons.Exercise(3, "After wandering through the scorching desert for exactly three weeks, hallucinating about giant dancing ice cream cones and talking cactuses, the brave but extremely dehydrated explorer finally stumbled upon a hidden oasis. He dropped to his knees, drank the crystal clear water, and muttered: 'I really should have ___ (mitgebracht) more water bottles. Next time, I will definitely ___ (mieten) a camel. Anyway, I am completely ___ (gerettet)!'", new String[]{"brought", "rent", "saved"}));
        questions.add(new Lessons.Exercise(1, "To 'spill the beans' means to...", "reveal a secret", new String[]{"drop your food", "reveal a secret", "cook dinner"}));
        questions.add(new Lessons.Exercise(4, "(only / not / he / is / a / ninja / but / also / a / chef)", "Not only is he a ninja but also a chef", null));
        questions.add(new Lessons.Exercise(1, "It's high time you ___ (anfangen) studying for the wizard exam.", "started", new String[]{"start", "started", "have started"}));
        questions.add(new Lessons.Exercise(3, "Recent studies conducted at the University of Absurdity have shown that forcing squirrels to listen to heavy metal music significantly increases their ability to crack walnuts. Researchers firmly believe that if the subjects ___ (gehört hätten) to classical music instead, their nut-cracking efficiency ___ (wäre gesunken) by at least fifty percent.", new String[]{"had listened", "would have decreased"}));
        questions.add(new Lessons.Exercise(1, "I would rather you ___ (nicht beschwören) demons in the living room.", "didn't summon", new String[]{"don't summon", "didn't summon", "not summon"}));
        questions.add(new Lessons.Exercise(1, "The mission to Mars is bound ___ (sein) a total disaster.", "to be", new String[]{"being", "to be", "be"}));
        questions.add(new Lessons.Exercise(2, "Translate the idiom 'It's raining cats and dogs': Es ___ (regnet in Strömen).", "regnet in Strömen", null));
        questions.add(new Lessons.Exercise(4, "(end / the / by / of / the / movie / everybody / will / have / cried)", "By the end of the movie everybody will have cried", null));
        return questions;
    }

    public static ArrayList<Lessons.Exercise> getReview() {
        ArrayList<Lessons.Exercise> questions = new ArrayList<>();
        questions.addAll(getSection1());
        questions.addAll(getSection2());
        questions.addAll(getSection3());
        questions.addAll(getSection4());
        questions.addAll(getSection5());
        return questions;
    }
}
