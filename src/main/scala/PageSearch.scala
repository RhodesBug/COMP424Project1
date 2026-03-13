import scala.math.log
import scala.collection.parallel.CollectionConverters._

object PageSearch {
    /**
     * @param pages  a list of RankedWebPage objects to be searched
     * @param query  a list of search terms to be counted in those pages
     * @return       a list of the number of times any of the terms appeared in each page in the same order as given
     */
    def count(pages: List[RankedWebPage], query: List[String]): List[Double] =
        @annotation.tailrec
        def countOccurrences(text: String, term: String, start: Int = 0, acc: Int = 0): Int =
            val idx = text.indexOf(term, start)
            if idx == -1 then acc
            else countOccurrences(text, term, idx + 1, acc + 1)
        def countTermsInPage(page: RankedWebPage): Double =
            val text = page.text.toLowerCase
            query.foldLeft(0.0)((acc, term) => acc + countOccurrences(text, term.toLowerCase))
        pages.map(countTermsInPage)

    /**
     * @param pages a list of RankedWebPage objects to be searched
     * @param query a list of search terms to be counted in those pages
     * @return      a list of the term-frequency of the occurrences of those terms in each page in the same order given
     */
    def tf(pages: List[RankedWebPage], query: List[String]): List[Double] = {
        List() // TODO: implement this method and remove this stub
    }

    /**
     * @param pages a list of RankedWebPage objects to be searched
     * @param query a list of search terms to be counted in those pages
     * @return      a list of the TF-IDF score for each page in the same order given
     */
    def tfidf(pages: List[RankedWebPage], query: List[String]): List[Double] = {
        List() // TODO: implement this method and remove this stub
    }
}