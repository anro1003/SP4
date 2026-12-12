public class TestMain {
    public static void main(String[] args)
    {
        YGOProDeckAPITest ygoTest = new YGOProDeckAPITest();
        JSONParserTest parserTest = new JSONParserTest();
        parserTest.parseTestData();
        ygoTest.sanityTest();
    }
}
